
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
                String country = fields[3];
                String plan = fields[4];
                if (plan.equals("free")){
                    String out = "1,0";
                    context.write(new Text(country), new Text(out));
                }
                else {
                    String out = "0,1";
                    context.write(new Text(country), new Text(out));
                }
    }
}
