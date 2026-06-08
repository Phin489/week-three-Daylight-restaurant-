import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.requiredHeight
import androidx.compose.foundation.layout.requiredWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.ContentScale.Crop
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun Menu(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
                .requiredWidth(width = 591.dp)
                .requiredHeight(height = 1192.dp)
                .background(color = Color.White)
        ) {
        Text(
            text = "Our menu ",
            color = ColorsColors.color_Labels_Vibrant_Controls_Primary.invoke(),
            style = TextStyle(
                        fontSize = 64.sp),
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 17.dp,
                                    y = 49.dp)
                        .requiredWidth(width = 302.dp)
                        .requiredHeight(height = 76.dp))
        Text(
            text = buildAnnotatedString {
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                        ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 32.sp)) {append(" Prime ribeye  ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                        ")}
    withStyle(style = SpanStyle(
        color = Color(0xffee8712),
        fontSize = 24.sp)) {append(" Ksh 1500     ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                     \n                                         Aged 28 days, served with seasonal vegetables  ")}},
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 42.dp,
                                    y = 453.dp)
                        .requiredWidth(width = 503.dp)
                        .requiredHeight(height = 88.dp))
        Text(
            text = buildAnnotatedString {
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                             ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 32.sp)) {append("Wagyu Tenderloin    ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                  ")}
    withStyle(style = SpanStyle(
        color = Color(0xffee8712),
        fontSize = 24.sp)) {append("Ksh 1500     ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                      A                                            Aged 28 days, served with seasonal vegetables  ")}},
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 37.dp,
                                    y = 693.dp)
                        .requiredWidth(width = 503.dp)
                        .requiredHeight(height = 88.dp))
        Text(
            text = buildAnnotatedString {
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                        ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 32.sp)) {append("    Tomahawk steak  ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                     ")}
    withStyle(style = SpanStyle(
        color = Color(0xffee8712),
        fontSize = 24.sp)) {append("Ksh 5000     ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                     \n                                                Aged 28 days, served with seasonal vegetables  ")}},
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 30.dp,
                                    y = 811.dp)
                        .requiredWidth(width = 501.dp)
                        .requiredHeight(height = 92.dp))
        Text(
            text = buildAnnotatedString {
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                        ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 32.sp)) {append(" Prime ribeye  ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                       ")}
    withStyle(style = SpanStyle(
        color = Color(0xffee8712),
        fontSize = 24.sp)) {append(" Ksh 1500     ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                     \n                                         Aged 28 days, served with seasonal vegetables  ")}},
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 42.dp,
                                    y = 559.dp)
                        .requiredWidth(width = 503.dp)
                        .requiredHeight(height = 88.dp))
        Image(
            painter = painterResource(id = R.drawable.unsplashm2qiyzxygbs),
            contentDescription = "unsplash:m2qIYZXyGbs",
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 37.dp,
                                    y = 441.dp)
                        .requiredWidth(width = 131.dp)
                        .requiredHeight(height = 88.dp)
                        .clip(shape = RoundedCornerShape(20.dp)))
        Image(
            painter = painterResource(id = R.drawable.unsplashv65tvnj3gxi),
            contentDescription = "unsplash:V65tvNj3GXI",
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 37.dp,
                                    y = 563.dp)
                        .requiredWidth(width = 131.dp)
                        .requiredHeight(height = 88.dp)
                        .clip(shape = RoundedCornerShape(20.dp)))
        Image(
            painter = painterResource(id = R.drawable.unsplash62xlglirtjc),
            contentDescription = "unsplash:62XLglIrTJc",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 35.dp,
                                    y = 685.dp)
                        .requiredWidth(width = 133.dp)
                        .requiredHeight(height = 88.dp)
                        .clip(shape = RoundedCornerShape(20.dp)))
        Image(
            painter = painterResource(id = R.drawable.unsplash7ayxpub4e9i),
            contentDescription = "unsplash:7AYxPUb4e9I",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 36.dp,
                                    y = 811.dp)
                        .requiredWidth(width = 133.dp)
                        .requiredHeight(height = 88.dp)
                        .clip(shape = RoundedCornerShape(20.dp)))
        Text(
            text = buildAnnotatedString {
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                        ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 32.sp)) {append("    Beef steak ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                            ")}
    withStyle(style = SpanStyle(
        color = Color(0xffee8712),
        fontSize = 24.sp)) {append("Ksh 5000     ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                     \n                                                Aged 28 days, served with seasonal vegetables  ")}},
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 30.dp,
                                    y = 921.dp)
                        .requiredWidth(width = 501.dp)
                        .requiredHeight(height = 92.dp))
        Text(
            text = buildAnnotatedString {
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                        ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 32.sp)) {append("    Goat meat                ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                    ")}
    withStyle(style = SpanStyle(
        color = Color(0xffee8712),
        fontSize = 24.sp)) {append("Ksh 5000     ")}
    withStyle(style = SpanStyle(
        color = Color.Black,
        fontSize = 20.sp)) {append("                                     \n                                                Aged 28 days, served with seasonal vegetables  ")}},
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 30.dp,
                                    y = 1047.dp)
                        .requiredWidth(width = 501.dp)
                        .requiredHeight(height = 92.dp))
        Box(
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 26.dp,
                                    y = 146.dp)
                        .requiredWidth(width = 481.dp)
                        .requiredHeight(height = 87.dp)
                        .clip(shape = RoundedCornerShape(20.dp))
                        .background(color = Color(0xffd9d9d9)))
        Text(
            text = "Search dishes...",
            color = Color.Black,
            style = TextStyle(
                        fontSize = 40.sp),
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 131.dp,
                                    y = 167.dp)
                        .requiredWidth(width = 376.dp)
                        .requiredHeight(height = 51.dp))
        Box(
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 42.dp,
                                    y = 298.dp)
                        .requiredWidth(width = 99.dp)
                        .requiredHeight(height = 90.dp)
                        .clip(shape = RoundedCornerShape(40.dp))
                        .background(color = Color(0xffd9d9d9)))
        Box(
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 181.dp,
                                    y = 298.dp)
                        .requiredWidth(width = 99.dp)
                        .requiredHeight(height = 90.dp)
                        .clip(shape = RoundedCornerShape(40.dp))
                        .background(color = Color(0xffd9d9d9)))
        Box(
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 443.dp,
                                    y = 298.dp)
                        .requiredWidth(width = 99.dp)
                        .requiredHeight(height = 90.dp)
                        .clip(shape = RoundedCornerShape(40.dp))
                        .background(color = Color(0xffd9d9d9)))
        Box(
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 319.dp,
                                    y = 298.dp)
                        .requiredWidth(width = 99.dp)
                        .requiredHeight(height = 90.dp)
                        .clip(shape = RoundedCornerShape(40.dp))
                        .background(color = Color(0xffd9d9d9)))
        Text(
            text = "All",
            color = Color.Black,
            style = TextStyle(
                        fontSize = 40.sp),
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 72.dp,
                                    y = 317.dp)
                        .requiredWidth(width = 89.dp)
                        .requiredHeight(height = 51.dp))
        Text(
            text = "All",
            color = Color.Black,
            style = TextStyle(
                        fontSize = 40.sp),
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 72.dp,
                                    y = 317.dp)
                        .requiredWidth(width = 89.dp)
                        .requiredHeight(height = 51.dp))
        Text(
            text = "beef",
            color = Color.Black,
            style = TextStyle(
                        fontSize = 40.sp),
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 200.dp,
                                    y = 317.dp)
                        .requiredWidth(width = 89.dp)
                        .requiredHeight(height = 51.dp))
        Text(
            text = "lamb",
            color = Color.Black,
            style = TextStyle(
                        fontSize = 40.sp),
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 335.dp,
                                    y = 317.dp)
                        .requiredWidth(width = 89.dp)
                        .requiredHeight(height = 51.dp))
        Text(
            text = "specia",
            color = Color.Black,
            style = TextStyle(
                        fontSize = 40.sp),
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 450.dp,
                                    y = 318.dp)
                        .requiredWidth(width = 89.dp)
                        .requiredHeight(height = 51.dp))
        Image(
            painter = painterResource(id = R.drawable.unsplashdibpzcftpl8),
            contentDescription = "unsplash:dIbPZcftpL8",
            modifier = Modifier
                        .align(alignment = Alignment.TopStart)
                        .offset(x = 35.dp,
                                    y = 924.dp)
                        .requiredWidth(width = 134.dp)
                        .requiredHeight(height = 86.dp)
                        .clip(shape = RoundedCornerShape(20.dp)))
        }
 }

@Preview(widthDp = 591, heightDp = 1192)
@Composable
private fun MenuPreview() {
    Menu(Modifier)
 }