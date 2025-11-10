/**
 * Die Klasse SuchenSortieren wurde automatisch erstellt: 
 * 
 * @author 
 * @version 7.2.2012
 */

public class Suchen
{
    /**
     * Konstruktor
     */
    public Suchen()
    {
    }

    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
    // Implementierung Suchalgorithmen //////////////////////////////////////////////////////////////////////////////////
    ////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    public int linearSearch(int pGesucht, int[] pZahlen)
    {
        int gefunden = 0;
        for( int i = 0;i < pZahlen.length; i++)
        {
            if(pGesucht == pZahlen[i])
            {
                gefunden = gefunden+1;  
            }
        }
        return gefunden;
    }

    public int binarySearch(int pGesucht, int[] pZahlen)
    {
        int links = 0;
        int rechts = pZahlen.length -1;
        int mitte;
        while (links <= rechts)
        {
            mitte = (links+rechts)/2;
            if (pZahlen[mitte] == pGesucht){
                return mitte;
            }
            else if (mitte < pGesucht){
                links= mitte +1;
            }
            else if (mitte> pGesucht){
                rechts= mitte-1;
            }
        }
        return -1;

    }

    public boolean binaereSuche(int pGesucht, int [] pZahlen, int pLinks, int pRechts){
        int mitte;
        mitte=(pLinks+pRechts)/2;
        if(pZahlen){
            return -1;
        
            }
        }
    }