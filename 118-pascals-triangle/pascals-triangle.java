class Solution {
    public List<List<Integer>> generate(int numRows) {
    List<List<Integer>> result = new ArrayList<>();//hold all list 

    if (numRows == 0) return result;//no row

    List<Integer> firstRow = new ArrayList<>();//1 row ki ek list bhnhyi as uspeh just 1 h
    firstRow.add(1);
    result.add(firstRow);//adsd row in final result

    if (numRows == 1) return result;//only 1 row

    for (int i = 1; i < numRows; i++) {
      List<Integer> prevRow = result.get(i - 1);//prev list store kri

      // Start the next row
      ArrayList<Integer> row = new ArrayList<>();
      row.add(1);//add 1 in begning
      for (int j = 0; j < i - 1; j++) {
        row.add(prevRow.get(j) + prevRow.get(j + 1));
      }
      row.add(1);//last m b 1 add kiya

      // Add this new row to final result
      result.add(row);
    }

    return result;
    }
}