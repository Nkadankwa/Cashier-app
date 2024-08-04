package com.example.pos.Casher.Activity

import com.example.pos.Casher.Beans.Db_casher
import com.example.pos.Casher.Beans.Db_cashmachineinfo

object GlobalObject {
    var currentcasher: Db_casher? = null

    var cashmachineinfo: Db_cashmachineinfo = Db_cashmachineinfo(0, "", "")
}
