package it.polito.bigdata.hadoop.exercise2;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.conf.Configured;
import org.apache.hadoop.fs.FileSystem;
import org.apache.hadoop.fs.Path;
import org.apache.hadoop.io.*;
import org.apache.hadoop.mapreduce.Job;
import org.apache.hadoop.mapreduce.lib.input.FileInputFormat;
import org.apache.hadoop.mapreduce.lib.input.TextInputFormat;
import org.apache.hadoop.mapreduce.lib.output.FileOutputFormat;
import org.apache.hadoop.mapreduce.lib.output.TextOutputFormat;
import org.apache.hadoop.util.Tool;
import org.apache.hadoop.util.ToolRunner;

public class DriverBigData extends Configured implements Tool {

  @Override
  public int run(String[] args) throws Exception {

    int numberOfReducers = Integer.parseInt(args[0]);
    Path inputDir = new Path(args[1]);
    Path outputDir = new Path(args[2]);
    Path tempDir = new Path(outputDir.getParent(), "_tmp_job1_" + System.currentTimeMillis());

    Configuration conf = this.getConf();
    FileSystem fs = FileSystem.get(conf);

    // ==========================================
    // JOB 1: Case per (Country, City)
    // ==========================================
    // ==========================================
    // JOB 1: Case per (Country, City)
    // ==========================================
    Job job1 = Job.getInstance(conf);
    job1.setJobName("HWC - Job 1 (Houses per City)");
    job1.setJarByClass(DriverBigData.class);

    FileInputFormat.addInputPath(job1, inputDir);
    FileOutputFormat.setOutputPath(job1, tempDir);

    job1.setInputFormatClass(TextInputFormat.class);
    job1.setOutputFormatClass(TextOutputFormat.class);

    job1.setMapperClass(MapperJob1.class);
    job1.setReducerClass(ReducerJob1.class);

    job1.setMapOutputKeyClass(Text.class);
    job1.setMapOutputValueClass(IntWritable.class);
    job1.setOutputKeyClass(Text.class);
    job1.setOutputValueClass(IntWritable.class);

    job1.setNumReduceTasks(numberOfReducers);

    if (!job1.waitForCompletion(true)) {
      if (fs.exists(tempDir)) {
        fs.delete(tempDir, true);
      }
      return 1;
    }

    // ==========================================
    // JOB 2: Media per Country e filtro > 10000
    // ==========================================
    Job job2 = Job.getInstance(conf);
    job2.setJobName("HWC - Job 2 (Avg Houses per City > 10000)");
    job2.setJarByClass(DriverBigData.class);

    FileInputFormat.addInputPath(job2, tempDir);
    FileOutputFormat.setOutputPath(job2, outputDir);

    job2.setInputFormatClass(TextInputFormat.class);
    job2.setOutputFormatClass(TextOutputFormat.class);


    

    job2.setMapOutputKeyClass(Text.class);
    job2.setMapOutputValueClass(Text.class);
    job2.setOutputKeyClass(Text.class);
    job2.setOutputValueClass(NullWritable.class);

    job2.setNumReduceTasks(numberOfReducers);

    boolean ok = job2.waitForCompletion(true);

    // Pulizia cartella temporanea
    if (fs.exists(tempDir)) {
      fs.delete(tempDir, true);
    }

    return ok ? 0 : 1;
  }

  public static void main(String[] args) throws Exception {
    int res = ToolRunner.run(new Configuration(), new DriverBigData(), args);
    System.exit(res);
  }
}