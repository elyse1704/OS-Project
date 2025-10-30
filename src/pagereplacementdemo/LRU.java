package pagereplacementdemo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

/**
 *
 * @author Elyse Dela Cruz
 */
public class LRU {
    int[] pages;
    int pageFaults = 0;
    int pageHits = 0;
    private int capacity;
    
    public LRU(int[] pages, int capacity) {
        this.pages = pages;
        this.capacity = capacity;
    }
    
    /**
     * Implements the Least Recently Used (LRU) page replacement algorithm.
     * The LinkedList 'lruList' is used to track usage order:
     * - Head of the list is the Least Recently Used (LRU) page.
     * - Tail of the list is the Most Recently Used (MRU) page.
     * On a hit, the page is moved to the tail (MRU).
     * On a fault, if capacity is full, the page at the head (LRU) is removed.
     * * @return A formatted string with the simulation results.
     */
    public String lruAlgorithm(){
        // Set for O(1) average time complexity lookups (for hits/faults)
        Set<Integer> memory = new HashSet<>(capacity);
        // LinkedList to maintain the order of use (LRU is at the head, MRU at the tail)
        LinkedList<Integer> lruList = new LinkedList<>();
        
        List<List<Integer>> frameHistory = new ArrayList<>();
        List<String> actionHistory = new ArrayList<>();
        
        // Reset counters for the LRU run
        this.pageFaults = 0;
        this.pageHits = 0;
        
        for (int page : pages) {
            if (!memory.contains(page)) {
                // Page Fault (F)
                if (memory.size() == capacity) {
                    // Remove the Least Recently Used page (at the head)
                    int lruPage = lruList.removeFirst();
                    memory.remove(lruPage);
                }
                
                // Add the new page to memory and to the end of the LRU list (Most Recently Used)
                memory.add(page);
                lruList.addLast(page);
                
                pageFaults++;
                actionHistory.add("F");
                System.out.println("Page " + page + ": Page Fault");
            } else {
                // Page Hit(H)
                
                // On a hit, the page becomes the Most Recently Used.
                // 1. Remove it from its current position.
                lruList.remove((Integer)page); // Cast to Integer to call the remove(Object) method
                // 2. Add it back to the tail of the list.
                lruList.addLast(page);
                
                pageHits++;
                actionHistory.add("H");
                System.out.println("Page " + page + ": Page Hit");
            }
            
            System.out.println("LRU Memory: " + lruList);
            
            // Record the current state of the frame (copy the list)
            List<Integer> currentFrame = new ArrayList<>(lruList);
            frameHistory.add(currentFrame);
        }
        
        // --- Output Generation ---
        
        StringBuilder output = new StringBuilder();
        output.append("LRU Algorithm Simulation\n");
        output.append("Number of Frames: ").append(capacity);
        output.append("\nReference String: \n");
        
        for(int i : pages){
            output.append(String.format("%-4d", i));
        }
        output.append("\n");
        
        // Print the frame history
        for(int x = 0; x < capacity; x++){
            output.append(String.format("Frame %d:      ", x + 1));
            
            for(int y = 0; y < pages.length; y++){
                List<Integer> frame = frameHistory.get(y);
                
                if(x < frame.size()){
                    // Note: Since lruList maintains MRU at the tail, 
                    // this output will display frames in LRU order (Frame 1 being the LRU slot)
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
        
        System.out.println("Total LRU Page Faults: " + pageFaults);
        return output.toString();
    }
}