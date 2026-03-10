class constructorprivate { 
    //Iska matlab hai ki is class ka object class ke bahar se create nahi kiya ja sakta.
    //Sirf same class ke andar se hi object banaya ja sakta hai.
    private constructorprivate() {
        System.out.println("Private Constructor Called");
    }

    public static void main(String args[]) {

        constructorprivate s1 = new constructorprivate();  //directly called

    }
}
    

