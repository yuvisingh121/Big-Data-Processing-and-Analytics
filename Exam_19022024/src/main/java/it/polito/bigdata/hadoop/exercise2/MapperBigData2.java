package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;
// import java.time.YearMonth;

// import org.apache.commons.net.ntp.TimeStamp;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * Exercise 1 - Mapper
 */
class MapperBigData2 extends Mapper<
                    LongWritable, // Input key type
                    Text,         // Input value type
                    Text,         // Output key type
                    IntWritable> {// Output value type
    
    // Write your code here
    private IntWritable ONE = new IntWritable(1);
    protected void map(
            LongWritable key,
            Text value,
            Context context) throws IOException, InterruptedException {
                String [] fields = value.toString().split(",");
                String userID = fields[0];
                context.write(new Text(userID), ONE);
            }
}