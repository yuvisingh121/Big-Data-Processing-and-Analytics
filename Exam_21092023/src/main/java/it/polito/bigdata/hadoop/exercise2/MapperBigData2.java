package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * Exercise 1 - Mapper
 */
class MapperJob2 extends Mapper<
                    LongWritable, // Input key type
                    Text,         // Input value type
                    Text,         // Output key type
                    Text> {// Output value type
    
    // Write your code here
    private IntWritable ONE = new IntWritable(1);
    protected void map(
            LongWritable key,
            Text value,
            Context context) throws IOException, InterruptedException {
                String [] fields = value.toString().split("\t");
                String SID = fields[0].split(",")[0];
                int count = Integer.parseInt(fields[1]);
                if(count > 10){
                    context.write(new Text(SID), new Text("(1,0)"));
                }
                else if (count <= 10){
                    context.write(new Text(SID), new Text("(0,1)"));
                }
            }
        }