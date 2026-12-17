package org.example;

public class Kitchen {
    private String typeOfDish;//Тип блюда
    private int price;//Цена одной партии
    private int totalprice;//сколько платим всего
    private int discount;//скидка
    private String batch;//Итоговый размер блюда
    private String kithcenAction;//действие на кухне
    private String minuteBeforeClose;//Кол-во минут до закрытя.\
    private int minutes;//Вычлиняем минуты из строки
    private int countOfDish;//Кол-во блюд

    private boolean isKitchenOpen;

    public Kitchen(String typeOfDish, int countOfDish, String minuteBeforeClose) {
        this.typeOfDish = typeOfDish;
        this.countOfDish = countOfDish;
        this.minuteBeforeClose = minuteBeforeClose;
    }

    //Проверяем открыта ли кухня
    public boolean isKictenOpen() {
        //Получаем сколько минут будем готовить Заказ.
        this.minutes = Integer.parseInt(minuteBeforeClose.split(" ")[0]);

        return this.minutes > 0;//Упрощено с помощью IDE
    }

    //Получаем цену с учетом умножения на кол-во партий.
    public int getTotalprice(String typeOfDish, int countOfDish) {
        switch (typeOfDish) {
            case "SHAWARMA_CLASSIC": {
                this.price = 220;
                this.kithcenAction = "grill 4 min";
            }
            break;

            case "SHAWARMA_XL": {
                this.price = 320;
                this.kithcenAction = "grill 7 min";
            }
            break;
            case "FALAFEL": {
                this.price = 180;
                this.kithcenAction = "fry 5 min";
            }
            break;
            case "DRINK": {
                this.price = 90;
                this.kithcenAction = "pour & serve";
            }
            break;
            default: {
                this.price = 0;
                this.kithcenAction = "manual check";
            }
        }
        this.price = price * countOfDish;

        if (price >= 2000) {
            discount = 15;
        } else if (price >= 1000) {
            discount = 10;
        } else if (price >= 500) {
            discount = 5;
        } else if (price < 500) {
            discount = 0;
        }
        return price - (price * discount / 100);
    }

    public String getSizeBatch(int countOfDish) {
        return countOfDish >= 5 ? "big batch" : (countOfDish >= 2 ? "small batch" : "single");
    }


    public void printDocument() {
        this.totalprice = getTotalprice(typeOfDish, countOfDish);
        this.batch = getSizeBatch(countOfDish);
        System.out.println("[ORDER]   " + this.typeOfDish + " x" + this.countOfDish);
        System.out.println("[PRICE]   " + this.price + " -> " + this.totalprice + " (-" + this.discount + "%)");
        System.out.println("[BATCH]   " + this.batch);
        System.out.println("[KITCHEN] " + this.kithcenAction);
        System.out.println("[CLOSE]   " + (isKictenOpen() ? this.minutes + " min left" : "kitchen closed - reject"));
    }
}