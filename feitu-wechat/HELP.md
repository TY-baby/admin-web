verify RRL:
//    private static String TOKEN = "87gG87huY79h98huh987hDn8"; // 替换为你的Token
//
//    @GetMapping("/verify")
//    public String verify(@RequestParam String signature,
//                         @RequestParam String timestamp,
//                         @RequestParam String nonce,
//                         @RequestParam String echostr) {
//        String[] arr = {TOKEN, timestamp, nonce};
//        Arrays.sort(arr);
//        System.out.println(signature);
//        System.out.println(timestamp);
//        System.out.println(nonce);
//        System.out.println(echostr);
//        StringBuilder content = new StringBuilder();
//        for (String anArr : arr) {
//            content.append(anArr);
//        }
//
//        String generatedSignature = getSha1(content.toString());
//
//        if (generatedSignature != null && generatedSignature.equals(signature)) {
//            return echostr;
//        } else {
//            return "";
//        }
//    }
//
//    private String getSha1(String str) {
//        try {
//            MessageDigest md = MessageDigest.getInstance("SHA-1");
//            md.update(str.getBytes());
//            byte[] result = md.digest();
//
//            StringBuilder sb = new StringBuilder();
//            for (byte b : result) {
//                int val = ((int) b) & 0xff;
//                if (val < 16) {
//                    sb.append("0");
//                }
//                sb.append(Integer.toHexString(val));
//            }
//            return sb.toString();
//        } catch (NoSuchAlgorithmException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }

txt:
@GetMapping(value = "/MP_verify_39DaBRYKBFBViM2s.txt", produces = MediaType.TEXT_PLAIN_VALUE)
public ResponseEntity<String> getFile() throws IOException {
System.out.println("11111111111111");
Resource resource = new ClassPathResource("MP_verify_39DaBRYKBFBViM2s.txt");
InputStream inputStream = resource.getInputStream();
String content = readInputStream(inputStream);
return ResponseEntity.ok().body(content);
}
@GetMapping("/text")
public String test1(){
return "Hellp World!";
}
private String readInputStream(InputStream inputStream) {
try (Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8.name())) {
return scanner.useDelimiter("\\A").next();
}
}