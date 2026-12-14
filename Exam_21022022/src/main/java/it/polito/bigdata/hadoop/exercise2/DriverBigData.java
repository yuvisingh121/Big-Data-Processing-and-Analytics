package it.polito.bigdata.hadoop.exercise2;

import org.apache.hadoop.conf.Configuration;
import org.apache.hadoop.conf.Configured;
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

    Path inputDir;  // Ora rappresenta un'intera cartella HDFS
    Path outputDir;
    int numberOfReducers;
    int exitCode;  
  
    // 1. Parsing dei parametri da riga di comando
    numberOfReducers = Integer.parseInt(args[0]);
    inputDir = new Path(args[1]);
    outputDir = new Path(args[2]);
    
    Configuration conf = this.getConf();

    // 2. Inizializzazione del Job
    Job job = Job.getInstance(conf); 

    // Assegnazione del nome al Job
    job.setJobName("Exam21022022");
    
    // Passando inputDir, Hadoop leggerà in automatico TUTTI i file contenuti nella cartella
    FileInputFormat.addInputPath(job, inputDir);
    FileOutputFormat.setOutputPath(job, outputDir);
    
    job.setJarByClass(DriverBigData.class);
    
    // ==========================================
    // SEZIONE DA COMPILARE
    // ==========================================

    // 3. Formati di Input e Output dei file
    job.setInputFormatClass(TextInputFormat.class);   // Change if necessary
    job.setOutputFormatClass(TextOutputFormat.class); // Change if necessary
       
    // 4. Configurazione della classe Mapper
    job.setMapperClass(MapperBigData.class);
    
    // 5. Tipi di chiave/valore emessi dal Mapper
    job.setMapOutputKeyClass(Text.class);           // Change if necessary
    job.setMapOutputValueClass(IntWritable.class);         // Change if necessary
    
    // 6. Configurazione della classe Reducer
    job.setReducerClass(ReducerBigData.class);
        
    // 7. Tipi di chiave/valore finali emessi dal Reducer
    job.setOutputKeyClass(Text.class);             // Change if necessary
    job.setOutputValueClass(IntWritable.class);    // Change if necessary

    // ==========================================

    // 8. Impostazione del numero di reducer task
    job.setNumReduceTasks(numberOfReducers);
    
    // 9. Esecuzione del job
    if (job.waitForCompletion(true))
      exitCode = 0;
    else
      exitCode = 1;
      
    return exitCode;
  }

  public static void main(String args[]) throws Exception {
	// Exploit the ToolRunner class to "configure" and run the Hadoop application
    int res = ToolRunner.run(new Configuration(), new DriverBigData(), args);

    System.exit(res);
  }
}