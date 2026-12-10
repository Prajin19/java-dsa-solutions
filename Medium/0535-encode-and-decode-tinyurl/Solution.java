/*
 * 535. Encode and Decode TinyURL
 * Difficulty: Medium
 * Topics: Hash Table, String, Design, Hash Function
 * Problem: https://leetcode.com/problems/encode-and-decode-tinyurl/
 * Accepted: 2026-02-05 | Runtime: 3 ms | Memory: 44.2 MB
 */

public class Codec {

    Map<String,String> codeDB=new HashMap<>(),urlDB=new HashMap<>();
    static final String characters="0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    Random rand=new Random();

    private String getCode(){
        char[] code=new char[6];
        for(int i=0;i<6;i++)
            code[i]=characters.charAt(rand.nextInt(62));
        return "http://tinyurl.com/"+String.valueOf(code);
    }

    // Encodes a URL to a shortened URL.
    public String encode(String longUrl) {
        if(urlDB.containsKey(longUrl))
            return urlDB.get(longUrl);
        String code=getCode();
        while(codeDB.containsKey(code))
            code=getCode();
        codeDB.put(code,longUrl);
        urlDB.put(longUrl,code);
        return code;
    }

    // Decodes a shortened URL to its original URL.
    public String decode(String shortUrl) {
        return codeDB.get(shortUrl);
    }
}

// Your Codec object will be instantiated and called as such:
// Codec codec = new Codec();
// codec.decode(codec.encode(url));
