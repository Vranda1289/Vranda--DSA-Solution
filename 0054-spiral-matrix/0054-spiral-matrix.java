class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        ArrayList<Integer> list=new ArrayList<>();

        int n=matrix.length;

        int colStart=0;
        int colEnd=matrix[0].length-1;

        int rowStart=0;
        int rowEnd=matrix.length-1;

        while(colStart<=colEnd && rowStart<=rowEnd){
            //right
            for(int i=colStart; i<=colEnd; i++){
                list.add(matrix[rowStart][i]);
            }
            rowStart++;

            //bottom
            for(int i=rowStart; i<=rowEnd; i++){
                list.add(matrix[i][colEnd]);
            }
            colEnd--;

            //left
            if(rowStart<=rowEnd){
                for(int i=colEnd; i>=colStart; i--){
                    list.add(matrix[rowEnd][i]);
                }
                rowEnd--;
            }

            //up
            if(colStart<=colEnd){
                for(int i=rowEnd; i>=rowStart; i--){
                    list.add(matrix[i][colStart]);
                }
                colStart++;
            }
        }
        return list;
    }
}