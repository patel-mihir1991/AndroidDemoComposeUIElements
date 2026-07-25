package com.example.demo.presentation.ui.element

import android.widget.Space
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


@Composable
fun ButtonPracticeScreen() {
    Column {
        //filled button
        Button(
            onClick = {
            }
        ) {
            Text(
                text = "Button"
            )
        }

        MySpacer()

        //outline button
        OutlinedButton(
            onClick = {

            }
        ) {
            Text(
                text = "OutlinedButton"
            )
        }

        MySpacer()

        //text button
        TextButton(
            onClick = {

            }
        ) {
            Text(
                text = "Text Button"
            )
        }

        MySpacer()

        //icon button
        IconButton(
            onClick = {

            }
        ) {
            Icon(
                imageVector = Icons.Default.Favorite,
                contentDescription = "Favorite"
            )
        }

        MySpacer()

        //button with icon and text
        Button(
            onClick = {

            }) {
            Icon(
                imageVector = Icons.Default.Call,
                contentDescription = "Call"
            )
            Text(
                text = "Call"
            )
        }

        //round corner button
        Button(
            onClick = {

            },
            shape = RoundedCornerShape(
                12.dp
            )
        ){
            Text(
                text = "Round Corner Button"
            )
        }

        MySpacer()
        Button(
            onClick = { },
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Red,
                contentColor = Color.White
            )
        ) {
            Text("Delete")
        }
    }
}

@Composable
fun MySpacer(
    modifier: Modifier = Modifier
) {
    Spacer(modifier = modifier)
}