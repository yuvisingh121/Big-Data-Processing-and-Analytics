
package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;
// import java.security.Timestamp;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * Exercise 1 - Mapper
 */

class MapperBigData extends Mapper<
        LongWritable, // Input key type
        Text,         // Input value type
        Text,         // Output key type
        IntWritable> { // Output value type

    private static final IntWritable ONE = new IntWritable(1);
    private final Text outKey = new Text();

    @Override
    protected void map(
            LongWritable key,
            Text value,
            Context context) throws IOException, InterruptedException {

        String line = value.toString().trim();
        if (line.isEmpty()) {
            return;
        }

        String[] fields = line.split(",");
        if (fields.length < 1) {
            return;
        }

        String timestamp = fields[0].trim();
        if (timestamp.length() < 4) {
            return;
        }

        String year = timestamp.substring(0, 4);
        outKey.set(year);
        context.write(outKey, ONE);
    }
}
