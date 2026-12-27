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
                boolean hasAccepted = false;
                int numRejections = 0;
                
                for (Text text : values) {
                    String status = text.toString();
                    if(status.equals("Accepted")){
                        hasAccepted = true;
                    }
                    if(status.equals("Rejected")){
                        numRejections ++;
                    }
                }

                if((hasAccepted == false) && (numRejections > 10)){
                    context.write(key, new IntWritable(numRejections));
                }
    }
}
