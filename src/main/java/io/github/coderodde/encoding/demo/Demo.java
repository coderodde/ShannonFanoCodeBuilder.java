package io.github.coderodde.encoding.demo;

import io.github.coderodde.encoding.CodeWord;
import io.github.coderodde.encoding.ShannonFanoCodeBuilder;
import java.util.HashMap;
import java.util.Map;

/**
 * This class runs some demonstration on Shannon-Fano coding.
 * 
 * @author Rodion "rodde" Efremov
 * @version 1.0.0 (Oct 27, 2025)
 * @since 1.0.0 (Oct 27, 2025)
 */
final class Demo {
    
    public static void main(String[] args) {
        geeksForGeeksDemo();
        week1Task3();
    }
    
    private static void geeksForGeeksDemo() {
        System.out.println("--- GeekForGeeks distribution ---");
        
        final Map<Character, Double> probabilityDistribution = new HashMap<>();
        
        // This probability distribution is from
        // https://www.geeksforgeeks.org/dsa/shannon-fano-algorithm-for-data-compression/
        probabilityDistribution.put('a', 0.22);
        probabilityDistribution.put('b', 0.28);
        probabilityDistribution.put('c', 0.15);
        probabilityDistribution.put('d', 0.30);
        probabilityDistribution.put('e', 0.05);

        final Map<Character, CodeWord> coding = 
                ShannonFanoCodeBuilder.encode(probabilityDistribution);
        
        System.out.println(coding);
    }
    
    private static void week1Task3() {
        System.out.println("--- Week 1 Task 3 ---");
        
        final Map<Character, Double> probabilityDistribution = new HashMap<>();
        
        probabilityDistribution.put('a', 0.38);
        probabilityDistribution.put('b', 0.17);
        probabilityDistribution.put('c', 0.16);
        probabilityDistribution.put('d', 0.15);
        probabilityDistribution.put('e', 0.14);

        final Map<Character, CodeWord> coding = 
                ShannonFanoCodeBuilder.encode(probabilityDistribution);
        
        System.out.println(coding);
        
    }
}
