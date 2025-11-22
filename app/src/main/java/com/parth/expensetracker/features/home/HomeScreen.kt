package com.parth.expensetracker.features.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.parth.expensetracker.R
import com.parth.expensetracker.Utils
import com.parth.expensetracker.data.model.ExpenseEntity
import com.parth.expensetracker.ui.theme.Zinc
import com.parth.expensetracker.viewmodel.HomeViewModel
import com.parth.expensetracker.viewmodel.HomeViewModelFactory
import com.parth.expensetracker.widgets.ExpenseTextView

@Composable
fun HomeScreen(navController: NavController){

    val viewModel : HomeViewModel = HomeViewModelFactory(LocalContext.current).create(HomeViewModel::class.java)

    Surface(modifier = Modifier.fillMaxSize()) {
        ConstraintLayout(modifier = Modifier.fillMaxSize()) {
            val (nameRow, card, list, topBar) = createRefs()
            Image(painter = painterResource(id = R.drawable.ic_topbar),
                contentDescription = null,
                modifier = Modifier
                    .constrainAs(topBar) {
                        top.linkTo(parent.top)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    })
            Box(modifier = Modifier
                .fillMaxWidth()
                .padding(top = 64.dp, start = 24.dp, end = 24.dp)
                .constrainAs(nameRow) {
                    top.linkTo(parent.top)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                }) {
                Column {
                    ExpenseTextView(text = "Good Afternoon", fontSize = 16.sp, color = Color.White)
                    ExpenseTextView(text = "CODETECH GUIDE",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                /*Image(
                    painter = painterResource(id = R.drawable.ic_notification),
                    contentDescription = null,
                    modifier = Modifier.align(Alignment.CenterEnd)
                )*/
            }
            val state = viewModel.expenses.collectAsState(initial = emptyList())
            val expenses = viewModel.getTotalExpense(state.value)
            val income = viewModel.getTotalIncome(state.value)
            val balance = viewModel.getBalance(state.value)

            CardItem(modifier = Modifier
                    .constrainAs(card) {
                        top.linkTo(nameRow.bottom)
                        start.linkTo(parent.start)
                        end.linkTo(parent.end)
                    },balance, income, expenses)

            TransactionList(modifier = Modifier
                .constrainAs(list){
                    top.linkTo(card.bottom)
                    start.linkTo(parent.start)
                    end.linkTo(parent.end)
                    bottom.linkTo(parent.bottom)
                    height = Dimension.fillToConstraints
                }, list = state.value
            )

//            Image(
//                painter = painterResource(id = R.drawable.ic_addbutton),
//                contentDescription = null,
//                modifier = Modifier
//                    .constrainAs(add){
//                        bottom.linkTo(parent.bottom)
//                        end.linkTo(parent.end)
//                    }
//                        .padding(40.dp)
//                        .size(64.dp)
//                        .clip(CircleShape)
//                        .clickable{
//                            navController.navigate("/add")
//                        }
//            )
        }
    }
}

@Composable
fun CardItem(modifier: Modifier, balance: String, income: String, expenses: String){
    Column(
        modifier = modifier
            .padding(16.dp)
            .fillMaxWidth()
            .shadow(16.dp, RoundedCornerShape(16.dp))
            .height(200.dp)
            .background(Zinc)
            .padding(16.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth().weight(1f)) {
            Column(modifier = Modifier.align(Alignment.CenterStart)){
                ExpenseTextView(text = "Total Balance",
                    fontSize = 20.sp,
                    color = Color.White
                )
                ExpenseTextView(text = balance,
                    fontSize = 24.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
            /*Image(
                painter = painterResource(id = R.drawable.dots_menu),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 16.dp)
            )*/
        }

        Box(modifier = Modifier
            .fillMaxWidth()
            .weight(1f),
        ){
            CardRowItem(
                modifier = Modifier.align(Alignment.CenterStart),
                title = "Income",
                amount = income,
                image = R.drawable.ic_income
            )
            CardRowItem(
                modifier = Modifier.align(Alignment.CenterEnd),
                title = "Expense",
                amount = expenses,
                image = R.drawable.ic_expense
            )
        }
    }
}

@Composable
fun CardRowItem(modifier: Modifier,title:String, amount: String, image: Int){
    Column(modifier = modifier){
        Row {
            Image(
                painter = painterResource(id = image),
                contentDescription = null
            )
            Spacer(modifier = Modifier.size(8.dp))

            ExpenseTextView(text = title,
                fontSize = 16.sp,
                color = Color.White,
                modifier = Modifier.padding(top = 2.dp)
            )

        }
        ExpenseTextView(
            text = amount,
            fontSize = 24.sp,
            color = Color.White,
            modifier = Modifier.padding(start = 4.dp, top = 2.dp)
        )
    }
}

@Composable
fun TransactionList(modifier: Modifier, list:List<ExpenseEntity>, title : String = "Recent Transactions"){
    LazyColumn(modifier = modifier.padding(horizontal = 16.dp)){
        item {
            Box(modifier = modifier.fillMaxWidth()){
                ExpenseTextView(
                    text = "Recent Transactions",
                    fontSize = 24.sp,
                )
                if(title == "Recent Transactions"){
                    ExpenseTextView(
                        text = "See all",
                        fontSize = 20.sp,
                        modifier = Modifier.align(Alignment.CenterEnd)
                    )
                }
            }
        }
        items(list){ item ->
            TransactionItem(
                title = item.title,
                category = item.category,
                date = item.date.toString(),
                amount = item.amount.toString(),
                icon = Utils.getItemIcon(item),
                color = if(item.type == "Expense") Color.Red else Color.Green
            )
        }
    }
}

@Composable
fun TransactionItem(title: String, category: String, icon : Int, amount: String, date: String, color : Color){
    Box(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)){
        Row{
            Image(
                painter = painterResource(id = icon),
                contentDescription = null,
                modifier = Modifier.size(50.dp)
            )
            Spacer(modifier = Modifier.size(8.dp))

            Column{
                ExpenseTextView(text = title,
                    fontSize = 20.sp,
                    color = Color.Black,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier.padding(top = 4.dp)
                )
                ExpenseTextView(text = date,
                    fontSize = 14.sp,
                    color = Color.Black
                )
            }
        }
        ExpenseTextView(
            text = amount,
            fontSize = 20.sp,
            modifier = Modifier.align(Alignment.CenterEnd),
            fontWeight = FontWeight.SemiBold,
            color = color
        )
    }
}

@Composable
@Preview(showBackground = true)
fun PreviewHomeScreen(){
    HomeScreen(rememberNavController())
}

