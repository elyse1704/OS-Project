package pagereplacementdemo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
/**
 *
 * @author Elyse Dela Cruz
 */
public class Fifo {
    int[] pages;
    int pageFaults = 0;
    int pageHits = 0;
    private int capacity;
    
    public Fifo(int[] pages, int capacity) {
        this.pages = pages;
        this.capacity = capacity;
    }
    
    public String FifoAlgorithm(){
        Set<Integer> memory = new HashSet<>(capacity);
        Queue<Integer> queue = new LinkedList<>();
        List<List<Integer>> frameHistory = new ArrayList<>();
        List<String> actionHistory = new ArrayList<>();
        
        for (int page : pages) {
            if (!memory.contains(page)) {
                // Page Fault (F)
                if (memory.size() == capacity) {
                    int oldest = queue.poll();
                    memory.remove(oldest);
                }
                memory.add(page);
                queue.add(page);
                pageFaults++;
                actionHistory.add("F");
                System.out.println("Page " + page + ": Page Fault");
            } else {
                // Page Hit(H)
                pageHits++;
                actionHistory.add("H");
                System.out.println("Page " + page + ": Page Hit");
            }
            
            System.out.println("FIFO Memory: " + queue);
            
            List<Integer> currentFrame = new ArrayList<>(queue);
            frameHistory.add(currentFrame);
        }
        
        StringBuilder output = new StringBuilder();
        output.append("FIFO Algorithm Simulation\n");
        output.append("Number of Frames: ").append(capacity);
        output.append("\nReference String: \n");
        
        for(int i : pages){
            output.append(String.format("%-4d", i));
        }
        output.append("\n");
        
        for(int x = 0; x < capacity; x++){
            output.append(String.format("Frame %d:          ", x + 1));
            
            for(int y = 0; y < pages.length; y++){
                List<Integer> frame = frameHistory.get(y);
                
                if(x < frame.size()){
                    int pframe = frame.get(x);
                    output.append(String.format("%-4d", pframe));
                } else {
                    output.append("    ");
                }
            }
            
            output.append("\n");
        }
        
        output.append("Hit & Fault:      ");
        for(String action : actionHistory){
            output.append(String.format("%-4s", action));
        }
        
        output.append("\n");
        output.append("Total Page Requests: ").append(pages.length).append("\n");
        output.append("Total Page Faults: ").append(pageFaults).append("\n");
        output.append("Total Page Hits: ").append(pageHits).append("\n");
        
        System.out.println("Total FIFO Page Faults: " + pageFaults);
        return output.toString();
    }
}