package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

// import org.apache.hadoop.io.FloatWritable;
// import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.NullWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

/**
 * Exercise 1 - Reducer
 */
class ReducerJob2 extends Reducer<
                Text,           // Input key type
                Text,           // Input value type
                Text,           // Output key type
                NullWritable>{  // Output value type
    
    // Write your code here
    protected void reduce (
                Text key,
                Iterable<Text> values,
                Context context) throws IOException, InterruptedException{
                    double sum_huouses = 0;
                    int num_cities = 0;
                    for (Text v : values) {
                        String [] pair = v.toString().split(",");
                        sum_huouses += Double.parseDouble(pair[0]);
                        num_cities += Integer.parseInt(pair[1]);
                    }
                    double avg = sum_huouses / num_cities;
                    if (avg > 10000) {
                        context.write(new Text(key.toString() + "," + avg), NullWritable.get());
                    }
                }
}
