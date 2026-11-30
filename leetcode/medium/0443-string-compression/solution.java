class Solution {

    public static List<Integer> digsExtRev(int num){

        List<Integer> list = new ArrayList<>();

        while(num != 0){
            int rem = num % 10;
            list.add(rem);
            num /= 10;
        }

        Collections.reverse(list);

        return list;

    }

    public int compress(char[] chars) {
        
        int write = 0, count = 1;

        for(int read=1; read<chars.length; read++){

            if(chars[read-1] == chars[read]) 
                count++;

            else{

                chars[write++] = chars[read-1];
                
                if(count > 1){

                    List<Integer> digs = digsExtRev(count);

                    for(int i=0; i<digs.size(); i++){
                        chars[write++] = (char)('0' + digs.get(i));
                    }
                }
                
                count = 1;
            }


        }

        chars[write++] = chars[chars.length-1];

        if(count > 1){

            List<Integer> digs = digsExtRev(count);

            for(int i=0; i<digs.size(); i++){
                chars[write++] = (char)('0' + digs.get(i));
            }
        }

        return write;
    }
}