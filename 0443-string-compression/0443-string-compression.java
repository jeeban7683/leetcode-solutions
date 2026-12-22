class Solution {
    public int compress(char[] chars) {
        int read =  0;
        int write = 0;

        while( read < chars.length ){
            char current = chars[read];
            int count = 0;
// for to read the consecutive character
            while(read < chars.length && chars[read] == current){
                read++;
                count++;
            }
// for to write the char
            chars[write] = current;
            write++;

            if(count > 1){
                 String str = String.valueOf(count);

                for (char digit : str.toCharArray()) {
                    chars[write] = digit;
                    write++;
                }
            }
            }
            return write;
        
    }
}