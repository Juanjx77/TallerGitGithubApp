
package com.example.instagram.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.instagram.model.Post

@Composable
fun PostCard(post: Post) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {



        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .padding(8.dp)
        ) {

            AsyncImage(
                model = post.profileImageUrl,
                contentDescription = "Profile image",
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(text = post.username)

        }



        AsyncImage(
            model = post.imageUrl,
            contentDescription = "Post image",
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )



        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row {

                IconButton(onClick = {}) {
                    Icon(Icons.Default.FavoriteBorder, contentDescription = "Like")
                }

                IconButton(onClick = {}) {
                    Icon(Icons.Default.ChatBubbleOutline, contentDescription = "Comment")
                }

                IconButton(onClick = {}) {
                    Icon(Icons.Default.Send, contentDescription = "Share")
                }

            }

            IconButton(onClick = {}) {
                Icon(Icons.Default.BookmarkBorder, contentDescription = "Save")
            }

        }



        Text(
            text = "${post.likes} likes",
            modifier = Modifier.padding(horizontal = 12.dp)
        )



        Text(
            text = "${post.username} ${post.caption}",
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

    }
}
