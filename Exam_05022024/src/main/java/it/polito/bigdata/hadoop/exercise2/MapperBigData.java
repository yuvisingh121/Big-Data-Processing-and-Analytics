
package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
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
                    IntWritable> {// Output value type
    
    // Write your code here
    private IntWritable ONE = new IntWritable(1);
    protected void map(
            LongWritable key,
            Text value,
            Context context) throws IOException, InterruptedException {
                String [] fields = value.toString().split(",");
                String country = fields[4];
                String amateur = fields[6];
                if(amateur.equals("True")){
                    context.write(new Text(country), ONE);
                }
    }
}
