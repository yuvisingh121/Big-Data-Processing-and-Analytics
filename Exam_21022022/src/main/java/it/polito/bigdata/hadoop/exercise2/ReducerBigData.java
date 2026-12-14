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
                IntWritable,           // Input value type
                Text,           // Output key type
                IntWritable> {  // Output value type
    
    // Write your code here
    private String bestYear = null;
    private int maxPurchases = -1;

    protected void reduce(
            Text key,
            Iterable<IntWritable> values,
            Context context) throws IOException, InterruptedException {
                int sum = 0;
                for (IntWritable value : values) {
                    sum += value.get();
                }
                if (sum > maxPurchases){
                    maxPurchases = sum;
                    bestYear = key.toString();
                }
            }
    protected void cleanup(Context context) throws IOException, InterruptedException {
        if (bestYear != null) {
            context.write(new Text(bestYear), new IntWritable(maxPurchases));
        }
    }
}

/**
Attenzione al numero di reducer (setNumReduceTasks(1))
Se usi più di un reducer, ogni reducer calcolerebbe un proprio massimo locale e 
produrrebbe una riga di output in HDFS (es. uno per partizione). Per avere un solo 
risultato globale senza un secondo job, nel Driver devi impostare 1 solo reducer
 */