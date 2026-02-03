package com.ajmal.chatapp.features.chat

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.magnifier
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.ajmal.chatapp.R
import com.ajmal.chatapp.ui.theme.TextFieldFillColor

@Composable
fun ChatScreen(navController: NavController){
    val messages = listOf(
        ChatMessage("1", "Hello 👋", false),
        ChatMessage("2", "Hi! How are you?", true),
        ChatMessage("3", "I'm building a chat app 😄", false),
        ChatMessage("4", "Nice! Jetpack Compose is awesome 🔥", true)
    )
    Column(
        verticalArrangement = Arrangement.Bottom,
        modifier = Modifier.fillMaxHeight()
    ){
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp),
            reverseLayout = false
        ) {
            items(messages, key = { it.id }) { message ->
                MessageBubble(message)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().background(color = Color.White).imePadding().padding( top = 10.dp, bottom = 30.dp, start = 10.dp, end = 10.dp),
            verticalAlignment = Alignment.CenterVertically

        ){


            OutlinedTextField(
                value ="",
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor =  TextFieldFillColor,
                    unfocusedContainerColor =TextFieldFillColor,
                    focusedBorderColor = TextFieldFillColor,
                    unfocusedBorderColor =TextFieldFillColor,
                    errorBorderColor = TextFieldFillColor,
                    disabledBorderColor = TextFieldFillColor
                ),
                label = {Text("Type your message ....")},


                onValueChange = {


                },
                shape = RoundedCornerShape(10.dp),

          modifier = Modifier.weight(1f)

            )
            Spacer(Modifier.width(10.dp))
            Image(
                painter =  painterResource(id = R.drawable.ic_send),
                contentDescription = null,
                modifier = Modifier.size(40.dp)
                // keep image square (optional)
            )

        }

    }

}


data class ChatMessage(
    val id: String,
    val text: String,
    val isMe: Boolean
)
@Composable
fun MessageBubble(message: ChatMessage) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = if (message.isMe)
            Arrangement.End
        else
            Arrangement.Start
    ) {
        Column(
            modifier = Modifier
                .background(
                    color = if (message.isMe) Color(0xFFDCF8C6) else Color(0xFFEFEFEF),
                    shape = RoundedCornerShape(12.dp)
                )
                .padding(12.dp)
                .widthIn(max = 280.dp)
        ) {
            Text(
                text = message.text,
                color = Color.Black
            )
        }
    }
}
