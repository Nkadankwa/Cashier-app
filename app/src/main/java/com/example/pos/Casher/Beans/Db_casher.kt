package com.example.pos.Casher.Beans

class Db_casher {
    var casher_Code: String? = null
    var casher_PWD: String? = null
    var casher_Name: String? = null
    var casher_ID: Int = 0
    var casher_Status: Int = 0

    constructor()

    constructor(casher_Code: String?, casher_Name: String?, casher_ID: Int) {
        this.casher_Code = casher_Code
        this.casher_Name = casher_Name
        this.casher_ID = casher_ID
    }

    override fun toString(): String {
        return "Db_casher{" +
                "casher_Code='" + casher_Code + '\'' +
                ", casher_PWD='" + casher_PWD + '\'' +
                ", casher_Name='" + casher_Name + '\'' +
                ", casher_ID=" + casher_ID +
                '}'
    }
}
