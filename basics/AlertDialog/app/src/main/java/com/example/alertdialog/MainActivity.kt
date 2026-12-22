package com.example.alertdialog

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.support.v4.os.IResultReceiver._Parcel
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AlertDialog

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val btnDialog=findViewById<Button>(R.id.btnDialog1)
        val btnDialog2=findViewById<Button>(R.id.btnDialog2)
        val btnDialog3=findViewById<Button>(R.id.btnDialog3)

        val addContactDialog= AlertDialog.Builder(this)
            .setTitle("Add Contact")
            .setMessage("Do you want to add Mr Raghava to your contact list?")
            .setIcon(R.drawable.ic_add_contact_foreground)
            .setPositiveButton("Yes"){ _,_ ->
                Toast.makeText(this,"you added Mr.Raghava to your contact list",Toast.LENGTH_SHORT).show()

            }
            .setNegativeButton("No"){ _,_ ->
                Toast.makeText(this,"you did'nt added Mr.Raghava to your contact list",Toast.LENGTH_SHORT).show()

            }.create()

        btnDialog.setOnClickListener {
            addContactDialog.show()
        }
        val options= arrayOf("First Item","Second Item","Third Item")
        val singleChoiceDialog = AlertDialog.Builder(this)
            .setTitle("Choose one of these options")
            .setSingleChoiceItems(options,0){ dialogInterface,i->
                Toast.makeText(this,"You clicked on ${options[i]}",Toast.LENGTH_SHORT).show()
            }
            .setPositiveButton("Accept"){_,_->
                Toast.makeText(this,"you accepted the single choice",Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Decline"){_,_ ->
                Toast.makeText(this,"you declined the single choice",Toast.LENGTH_SHORT).show()

            }

        btnDialog2.setOnClickListener {
            singleChoiceDialog.show()
        }
        val multiChoiceDialog = AlertDialog.Builder(this)
            .setTitle("Choose one of these options")
            .setMultiChoiceItems(options, booleanArrayOf(false,false,false)){ _, i,isChecked->
                if (isChecked) {
                    Toast.makeText(this, "You checked on ${options[i]}", Toast.LENGTH_SHORT).show()
                }
                else
                {
                    Toast.makeText(this, "You unchecked on ${options[i]}", Toast.LENGTH_SHORT).show()
                }
            }
            .setPositiveButton("Accept"){_,_->
                Toast.makeText(this,"you accepted the Multi choice",Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Decline"){_,_ ->
                Toast.makeText(this,"you declined the Multi choice",Toast.LENGTH_SHORT).show()

            }

        btnDialog3.setOnClickListener {
            multiChoiceDialog.show()
        }

    }
}