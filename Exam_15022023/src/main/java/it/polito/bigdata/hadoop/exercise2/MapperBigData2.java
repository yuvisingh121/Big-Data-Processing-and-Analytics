
package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

// import org.apache.hadoop.io.IntWritable;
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
    protected void map(
            LongWritable key,
            Text value,
            Context context) throws IOException, InterruptedException {
                String [] fields = value.toString().split("\t");
                String [] country_city = fields[0].split(",");
                String country = country_city[0];
                String num_houses = fields[1];
                context.write(new Text(country), new Text(num_houses + ", 1"));
    }
}