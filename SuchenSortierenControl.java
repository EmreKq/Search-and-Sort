/**
 * Die Klasse SuchenSortieren wurde automatisch erstellt: 
 * 
 * @author 
 * @version 7.2.2012
 */
import java.util.Random;

public class SuchenSortierenControl
{
    // Attribute
    public int[] zahlen;

    /**
     * Konstruktor
     */
    public SuchenSortierenControl()
    {
        zahlen = new int[10];
    }

    public String arrayErzeugen(int pLaenge, String pSortierung)
    {
        if (pLaenge < 1)
        {
            pLaenge = 1-pLaenge;
        }
        zahlen = new int[pLaenge];
        if (pSortierung.equals("sortiert"))
        {
            for (int i=0; i< zahlen.length; i++)
            {
                zahlen[i] = i;
            }
        }
        else if (pSortierung.equals("rückwärts"))
        {
            for (int i=0; i< zahlen.length; i++)
            {
                zahlen[i] = zahlen.length-1 - i;
            }
        }
        else
        {
            Random lZufall = new Random();
            for (int i=0; i< zahlen.length; i++)
            {
                zahlen[i] = lZufall.nextInt(100);
            }
        }
        return "Array der Länge " + pLaenge + " erzeugt. Vorsortierung: " + pSortierung + "\n\n";
    }

    public String suchen(int pGesucht, String pSuchalgorithmus)
    {
        Suchen such = new Suchen();
        int lErgebnis = -3;
        String ausgabe = "Suchen nach " + pGesucht + " mit " + pSuchalgorithmus + " gestartet...\n\n";
        final long lStartzeit = System.currentTimeMillis();
        if (pSuchalgorithmus.equals("Linear Search"))
        {
            lErgebnis = such.linearSearch(pGesucht,zahlen);
        }
        else if (pSuchalgorithmus.equals("Binary Search"))
        {
            lErgebnis = such.binarySearch(pGesucht,zahlen);
        }
        final long lEndzeit = System.currentTimeMillis();
        ausgabe += "Suchen mit " + pSuchalgorithmus + " abgeschlossen.\n   Ergebnis: " + lErgebnis + "\n   Dauer: " + (lEndzeit - lStartzeit) + " Millisekunden\n\n";
        return ausgabe;
    }

    public String sortieren(String pSortieralgorithmus)
    {
        Sortieren sort = new Sortieren();
        String ausgabe = "Sortierung mit " + pSortieralgorithmus + " gestartet...\n\n";
        final long lStartzeit = System.currentTimeMillis();
        if (pSortieralgorithmus.equals("InsertionSort"))
        {
            zahlen = sort.insertionSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("SelectionSort"))
        {
            zahlen = sort.selectionSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("BubbleSort"))
        {
            zahlen = sort.bubbleSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("ShellSort"))
        {
            zahlen = sort.shellSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("HeapSort"))
        {
            zahlen = sort.heapSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("QuickSort"))
        {
            zahlen = sort.quickSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("MergeSort"))
        {
            zahlen = sort.mergeSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("DistributionSort"))
        {
            zahlen = sort.distributionSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("BogoSort"))
        {
            zahlen = sort.bogoSort(zahlen);
        }
        else if (pSortieralgorithmus.equals("CombSort"))
        {
            zahlen = sort.combSort(zahlen);
        }
        final long lEndzeit = System.currentTimeMillis();
        ausgabe += "Sortierung mit " + pSortieralgorithmus + " abgeschlossen.\n   Dauer: " + (lEndzeit - lStartzeit) + " Millisekunden\n\n";
        return ausgabe;
    }

    public String arrayAusgabe()
    {
        String ausgabe = "";
        for (int i=0; i<zahlen.length; i++)
        {
            ausgabe += zahlen[i] + " ";
        }
        ausgabe += "\n\n";
        return ausgabe;
    }
}
