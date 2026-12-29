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
                int sumFree = 0;
                int sumNotFree = 0;
                for (Text v : values) {
                    String [] parts = v.toString().split(",");
                    int free = Integer.parseInt(parts[0]);
                    int notFree = Integer.parseInt(parts[1]);
                    sumFree += free;
                    sumNotFree += notFree;
                }
                if (sumNotFree == 0){
                    if(sumFree > 0){
                        context.write(key, new IntWritable(sumFree));
                    }
                }
    }
}
