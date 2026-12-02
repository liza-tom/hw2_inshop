package org.skypro.skyshop.article;


import org.skypro.skyshop.exceptions.BestResultNotFound;

public class SearchEngine {
    Searchable[] items;

    public SearchEngine(int size){
          this.items = new Searchable[size];
    }
    public Searchable[] search(String string) {
        int found = 0;
        Searchable[] res = new Searchable[5];
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                continue;
            }
            if (found > 5) {
                break;
            }
            if (items[i].getSearchTerm().contains(string)) {
                res[found] = items[i];
                found++;
            }
        }
        return res;
    }

    public void add(Searchable item) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = item;
                break;
            }
        }
    }

    public Searchable mostCommon (String search) throws BestResultNotFound {
        if (search == null || search.isEmpty()) {
            throw new BestResultNotFound("Search is empty");
        }
        int maxCount = 0;
        Searchable bestMatch = null;
        for (int i = 0; i < items.length; i++) {
            int count = 0;
            int index = 0;
            if (items[i] == null){
                continue;
            }
            String str = items[i].getSearchTerm();
            int substringIndex = str.indexOf(search, index);
            while (substringIndex != -1){
                count ++;
                index = substringIndex + search.length();
                substringIndex = str.indexOf(search, index);
            }
            if (count > maxCount) {
                maxCount = count;
                bestMatch = items[i];
            }
        }
        if (bestMatch == null){
            throw new BestResultNotFound( "'" + search + "' nothing was found");
        }
        return bestMatch;
    }
}
