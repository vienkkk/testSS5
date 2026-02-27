//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner sc = new Scanner(System.in);
    int choice;
    int count=-1;
    String testRegex="^[B]\\d{7}$";
    String [] MSSV = new String[100];
    while (true){
        choice=sc.nextInt();
        sc.nextLine();
        switch (choice){
            case 1:
                System.out.println("Danh sách MSSV");
                if(count==-1){
                    System.out.printf("Mảng rỗng");
                }else {
                    for (int i = 0; i <= count; i++) {
                        System.out.println(MSSV[i]);
                    }
                }
                break;
            case 2:
                while (true) {
                    System.out.println("Nhập MSSV: ");
                    String newMSSV = sc.nextLine();
                    if (newMSSV.matches(testRegex)) {
                        MSSV[count+1] = newMSSV;
                        count++;
                        System.out.println("Thêm thành công");
                        break;
                    } else {
                        System.out.println("Nhập lại");
                    }
                }
                break;
            case 3:
                System.out.println("Nhập vị trí cần sửa: ");
                int index = sc.nextInt();
                if(index<0&&index>count){
                    System.out.println("Vị trí sửa không hợp lệ");
                }else {
                    while (true) {
                        System.out.println("Nhập MSSV: ");
                        String newMSSV = sc.nextLine();
                        if (newMSSV.matches(testRegex)) {
                            MSSV[index] = newMSSV;
                            count++;
                            System.out.println("Thêm thành công");
                            break;
                        } else {
                            System.out.println("Nhập lại");
                        }
                    }
                }
                    break;
            case 4:
                System.out.println("Nhập tên cần tìm kiếm: ");
                String searchName = sc.nextLine();
                index=-1;
                for (int i =0;i<=count;i++){
                    if(searchName.equals(MSSV[i])){
                        index =i;
                        break;
                    }
                }
                if (index==-1){
                    System.out.println("Không tìm thấy");
                }else {
                    for (int i=index;i<=count;i++){
                        MSSV[i]=MSSV[i+1];
                    }
                    count--;
                }
                break;
            case 5:
                System.out.println("Nhập kí tự từ bàn phím ");
                String keyWord = sc.nextLine();
                String WordRegex = "(?i).*" + keyWord + ".*";
                boolean trueOrFalse = false;
                for (int i=0;i<=count;i++){
                    if(MSSV[i].matches(WordRegex)){
                        System.out.println(MSSV[i]);
                        trueOrFalse=true;
                    }
                }
                if (!trueOrFalse){
                    System.out.println("Không tìm thấy");
                }
                break;
            case 6:
                System.out.println("Kết thúc");
                return;
            default:
                System.out.printf("Nhập không hợp lệ");
        }
    }
}
