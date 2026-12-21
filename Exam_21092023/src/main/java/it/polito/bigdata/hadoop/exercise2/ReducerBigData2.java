package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Exercise 1 - Reducer
 */
class ReducerJob2 extends Reducer<
                Text,           // Input key type
                Text,           // Input value type
                Text,           // Output key type
                Text> {  // Output value type
    
    // Write your code here
    protected void reduce(
            Text key,
            Iterable<Text> values,
            Context context) throws IOException, InterruptedException {
                int longSum = 0;
                int shortSum = 0;
                for (Text v : values) {
                    String [] pair = v.toString().split(",");
                    longSum = Integer.parseInt(pair[0]);
                    shortSum = Integer.parseInt(pair[1]);
                }
                context.write(key, new Text(longSum + ", " + shortSum));
            }
        }