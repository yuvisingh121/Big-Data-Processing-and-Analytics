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
    private String bestOS = null;
    private int maxPurchase = -1;

    protected void reduce(
                Text key,
                Iterable<IntWritable> values,
                Context context) throws IOException, InterruptedException {
                    int sum = 0;

                    for (IntWritable value : values) {
                        sum += value.get();
                    }

                    if(sum > maxPurchase) {
                        maxPurchase = sum;
                        bestOS = key.toString();
                    }
                }
    protected void cleanup(Context context) throws IOException, InterruptedException{
        if(bestOS != null){
            context.write(new Text(bestOS), NullWritable.get());
        }
    }
}
