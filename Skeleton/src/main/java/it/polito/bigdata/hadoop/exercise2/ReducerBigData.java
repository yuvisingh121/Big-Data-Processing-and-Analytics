package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Exercise 1 - Reducer
 */
class ReducerBigData extends Reducer<
                Text,           // Input key type
                Text,           // Input value type
                Text,           // Output key type
                IntWritable> {  // Output value type
    
    // Write your code here
    protected void reduce(
            Text key,
            Iterable<Text> values,
            Context context) throws IOException, InterruptedException {
    
                int totalFree = 0;
                int totalNotFree = 0;

                for (Text value : values) {
                    String parts [] = value.toString().split(",");

                    totalFree += Integer.parseInt(parts[0]);
                    totalNotFree += Integer.parseInt(parts[1]);
                }

                if(totalFree > totalNotFree) {
                    int totalGameApps = totalFree + totalNotFree;
                    context.write(key, new IntWritable(totalGameApps));
                }

    }
}
