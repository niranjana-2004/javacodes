class item {
    int itemNo;
    String itemName;
    int qty,rate;

    item(int itemNo,String itemName){
        this.itemNo=itemNo;
        this.itemName=itemName;
    }
    item(int itemNo,String itemName,int qty){
        this.itemNo=itemNo;
        this.itemName=itemName;
        this.qty=qty;
    }
    item(int itemNo,String itemName,int qty,int rate){
        this.itemNo=itemNo;
        this.itemName=itemName;
        this.qty=qty;
        this.rate=rate;
    }

    void show(){
        System.out.println("Item no:" +itemNo);
        System.out.println("Item name:" +itemName);
        System.out.println("Quantity:" +qty);
        System.out.println("Rate:" +rate);
    }
}

class itemDemo{
    public static void main(String[] args) {
        item i1=new item(101,"Tea");
        item i2=new item(102,"Coffee",10);
        item i3=new item(103,"Sugar",15,140);

        i1.show();
        i2.show();
        i3.show();
    }
}