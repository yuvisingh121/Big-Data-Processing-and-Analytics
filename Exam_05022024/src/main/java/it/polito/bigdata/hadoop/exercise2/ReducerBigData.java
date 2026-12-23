package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Exercise 1 - Reducer
 */
class ReducerBigData extends Reducer<
                Text,           // Input key type
                IntWritable,           // Input value type
                Text,           // Output key type
                NullWritable> {  // Output value type
    
    // Write your code here
    String bestCountry = "";
    int maxNum = -1;
    protected void reduce(
            Text key,
            Iterable<IntWritable> values,
            Context context) throws IOException, InterruptedException {
                int sum = 0;
                for (IntWritable v : values) {
                    sum += v.get();
                }
                if(sum > maxNum){
                    maxNum = sum;
                    bestCountry = key.toString();
                }
    }
    protected void cleanup(Context context) throws IOException, InterruptedException {
        if(bestCountry != null){
            context.write(new Text(bestCountry), NullWritable.get());
        }
    }
}
