
package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;
/// import java.time.YearMonth;

// import org.apache.commons.net.ntp.TimeStamp;
import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

/**
 * Exercise 1 - Mapper
 */
class MapperBigData1 extends Mapper<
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
                String timeStamp = fields[0];
                String year = timeStamp.substring(0, 4);
                if (year.compareTo("2020") >= 0 && year.compareTo("2023") <= 0) {
                    String userIdItemId = fields[1] + "," + fields[2];
                    context.write(new Text(userIdItemId), ONE);
                }
    }
}
