
package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

// import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * Exercise 1 - Mapper
 */
class MapperBigData extends Mapper<
                    LongWritable, // Input key type
                    Text,         // Input value type
                    Text,         // Output key type
                    Text> {// Output value type
    
    // Write your code here

    protected void map(
            LongWritable key,
            Text value,
            Context context) throws IOException, InterruptedException {
                String [] fields = value.toString().split(",");
                String JobID = fields[1];
                int salary = Integer.parseInt(fields[2]);
                String status = fields[3];
                if(salary > 100000){
                    context.write(new Text(JobID), new Text(status));
                }
    }
}
