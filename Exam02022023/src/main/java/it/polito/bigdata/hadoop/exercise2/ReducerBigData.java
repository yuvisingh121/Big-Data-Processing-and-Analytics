package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;
// import org.mortbay.util.IO;

/**
 * Exercise 1 - Reducer
 */
class ReducerBigData extends Reducer<
                Text,           // Input key type
                IntWritable,           // Input value type
                Text,           // Output key type
                NullWritable> {  // Output value type
    
    // Write your code here
    int max_small_houses = -1;
    String city_max = "";
    protected void reduce(
            Text key,
            Iterable<IntWritable> values,
            Context context) throws IOException, InterruptedException {
                int sum_houses = 0;
                for (IntWritable value : values) {
                    sum_houses += value.get();
                }
                if (sum_houses > max_small_houses) {
                    city_max = key.toString();
                    max_small_houses = sum_houses;
                }
    }
    protected void cleanup(
            Context context) throws IOException, InterruptedException {
                if(city_max != null){
                    context.write(new Text(city_max), NullWritable.get());
                }
            }
}
