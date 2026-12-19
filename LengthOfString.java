String str = "test";
String res = "";

for (int i = str.length(); i >= 0; i--)
    res = str.charAt(i) + res;

System.out.println(res);
