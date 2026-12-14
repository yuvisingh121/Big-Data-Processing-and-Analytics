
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
                    IntWritable> {// Output value type
    
    // Write your code here
    private static IntWritable ONE = new IntWritable(1);
    protected void map (
                    LongWritable key,
                    Text value,
                    Context context) throws IOException, InterruptedException {
                        String [] fields = value.toString().split(",");
                        String releaseDate = fields[1].trim(); // formato "YYYY/MM/DD"
                        String OS = fields[2];

                        // Controlla se releaseDate è tra "2021/07/04" e "2022/07/03" (estremi inclusi)
                        boolean inRange = releaseDate.compareTo("2021/07/04") >= 0
                                    && releaseDate.compareTo("2022/07/03") <= 0;

                        if (inRange == true){
                            context.write(new Text(OS), ONE);
                        }
                    }
}
