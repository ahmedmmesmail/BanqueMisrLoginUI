package com.amcs.banquemisr

import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.amcs.banquemisr.ui.theme.BanqueMisrTheme
import java.util.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val savedLang = LocaleManager.getSelectedLanguage(this)
        LocaleManager.setLocale(this, savedLang)

        enableEdgeToEdge()
        setContent {
            BanqueMisrTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Login(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
    private fun setAppLanguage(languageTag: String) {
        LocaleManager.setLocale(this, languageTag)
        recreate()
    }
}


@Composable
fun Login(modifier: Modifier = Modifier) {
    var userField by rememberSaveable { mutableStateOf("") }
    var passField by rememberSaveable { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    val isLoginEnabled = userField.isNotBlank() && passField.isNotBlank()


    val context = LocalContext.current

    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .padding(start = 16.dp, top = 40.dp, end = 16.dp)
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(R.drawable.bm_icon),
                contentDescription = "Banque Misr icon",
                modifier = Modifier
                    .padding(8.dp)
                    .size(80.dp)
            )
            Text(
                text = stringResource(R.string.lang),
                color = Color(0xFF871e35),
                fontFamily = FontFamily(Font(R.font.cairoregular)),
                modifier = Modifier.clickable {
                    try {
                        val currentLang = Locale.getDefault().language
                        val newLang = if (currentLang == "ar") "en" else "ar"
                        LocaleManager.setLocale(context, newLang)
                        val activity = context as? Activity
                        activity?.let {
                            it.recreate()
                        }
                    } catch (e: Exception) {
                        e.printStackTrace()
                    }
                }
            )
        }
        Column(
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = userField,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color(0xFF871e35),
                    focusedLabelColor = Color(0xFF871e35),
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent
                ),
                onValueChange = { userField = it },
                label = {
                    Text(
                        stringResource(R.string.user),
                        fontFamily = FontFamily(Font(R.font.cairoregular))
                    )
                },
                modifier = Modifier
                    .fillMaxWidth(),
            )
            OutlinedTextField(
                value = passField,
                colors = TextFieldDefaults.colors(
                    focusedIndicatorColor = Color(0xFF871e35),
                    focusedLabelColor = Color(0xFF871e35),
                    focusedContainerColor = Color.Transparent,
                    unfocusedContainerColor = Color.Transparent
                ),
                onValueChange = { passField = it },
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    val image = if (passwordVisible)
                        Icons.Filled.VisibilityOff
                    else Icons.Filled.Visibility
                    val description = if (passwordVisible) "Hide password" else "Show password"
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(imageVector = image, description)
                    }
                },
                label = {
                    Text(
                        stringResource(R.string.pass),
                        fontFamily = FontFamily(Font(R.font.cairoregular))
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp, bottom = 8.dp)

            )
            Text(
                text = stringResource(R.string.forgot),
                color = Gray,
                style = TextStyle(textDecoration = TextDecoration.Underline),
                fontFamily = FontFamily(Font(R.font.cairoregular))
            )
            Button(
                onClick = { },
                enabled = isLoginEnabled,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isLoginEnabled) Color(0xFF871e35) else Color(0xFFEDD7DB),
                    contentColor = if (isLoginEnabled) White else Color(0xFF871e35),
                    disabledContainerColor = Color(0xFFEDD7DB),
                    disabledContentColor = White
                ),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 24.dp)
            ) {
                Text(
                    text = stringResource(R.string.login),
                    fontFamily = FontFamily(Font(R.font.cairoregular))
                )
            }
            Text(
                text = buildAnnotatedString {
                    append(stringResource(R.string.help))
                    withStyle(
                        style = SpanStyle(
                            color = Color(0xFF871e35),
                            textDecoration = TextDecoration.Underline,
                            fontWeight = FontWeight.SemiBold
                        ),
                    )
                    {
                        append(stringResource(R.string.contact))
                    }
                },
                fontFamily = FontFamily(Font(R.font.cairoregular)),
                modifier = Modifier
                    .padding(vertical = 24.dp)
            )

            Spacer(modifier = Modifier.height(32.dp))

            Divider(
                color = Color.LightGray,
                thickness = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            )


            Spacer(modifier = Modifier.height(10.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 4.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(
                    modifier = Modifier
                        .width(90.dp)
                        .height(110.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painterResource(R.drawable.our_products),
                        contentDescription = "our products",
                        modifier = Modifier
                            .size(64.dp)
                    )
                    Text(
                        text = stringResource(R.string.products),
                        fontFamily = FontFamily(Font(R.font.cairoregular)),
                        fontSize = 14.sp,
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                    )
                }
                Column(
                    modifier = Modifier
                        .width(90.dp)
                        .height(110.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painterResource(R.drawable.exchange_rate),
                        contentDescription = "exchange rate",
                        modifier = Modifier
                            .size(64.dp)
                    )
                    Text(
                        text = stringResource(R.string.rate),
                        fontFamily = FontFamily(Font(R.font.cairoregular)),
                        fontSize = 14.sp,
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                    )

                }
                Column(
                    modifier = Modifier
                        .width(90.dp)
                        .height(110.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painterResource(R.drawable.security_tips),
                        contentDescription = "security tips",
                        modifier = Modifier
                            .size(64.dp)
                    )
                    Text(
                        text = stringResource(R.string.tips),
                        fontFamily = FontFamily(Font(R.font.cairoregular))
                    )

                }
                Column(
                    modifier = Modifier
                        .width(90.dp)
                        .height(110.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Image(
                        painterResource(R.drawable.nearest_branch_or_atm),
                        contentDescription = "nearest branch or atm",
                        modifier = Modifier
                            .size(64.dp)
                    )
                    Text(
                        text = stringResource(R.string.nearest),
                        fontFamily = FontFamily(Font(R.font.cairoregular)),
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier
                            .padding(horizontal = 8.dp)
                    )

                }
            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun LoginPrev() {
    Login()
}