
package it.polito.bigdata.hadoop.exercise2;

import java.io.IOException;

// import org.apache.hadoop.io.IntWritable;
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
                    Text> {       // Output value type
    
    // Write your code here

    protected void map (
                    LongWritable key,
                    Text value,
                    Context context) throws IOException, InterruptedException {

                        String pair = "";

                        String fields [] = value.toString().split(",");

                        String Company = fields[4];
                        String category = fields[3];
                        Double price = Double.parseDouble(fields[2]);

                        if(category.equals("Game")){
                            if(price == 0){
                                pair = "1,0";
                            }
                            else {
                                pair = "0,1";
                            }
                            context.write(new Text(Company), new Text(pair));
                        }
                    }
}
