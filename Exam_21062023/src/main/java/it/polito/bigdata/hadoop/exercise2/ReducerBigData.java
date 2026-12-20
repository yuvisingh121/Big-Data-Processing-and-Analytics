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
    private String biggestMID = "";
    private int maxParticipants = -1;
    protected void reduce(
            Text key,
            Iterable<IntWritable> values,
            Context context) throws IOException, InterruptedException {
                int sum = 0;
                for (IntWritable v : values) {
                    sum += v.get();
                }
                String mid = key.toString();
                if (sum > maxParticipants || (sum == maxParticipants && mid.compareTo(biggestMID) > 0)){
                    maxParticipants = sum;
                    biggestMID = key.toString();
                }
    }
    protected void cleanup(Context context) throws IOException, InterruptedException{
        if(biggestMID != null){
            context.write(new Text(biggestMID), NullWritable.get());
        }
    }
}
