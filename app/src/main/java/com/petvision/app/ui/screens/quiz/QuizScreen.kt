package com.petvision.app.ui.screens.quiz

import androidx.compose.foundation.BorderStroke
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.R
import com.petvision.app.data.model.QuizQuestion
import com.petvision.app.data.repository.QuizRepository
import com.petvision.app.ui.components.ChevronIcon
import com.petvision.app.ui.components.ClayBackButton
import com.petvision.app.ui.components.ClayButton
import com.petvision.app.ui.components.ClayCard
import com.petvision.app.ui.components.ClayDefaults
import com.petvision.app.ui.components.ClayDepth
import com.petvision.app.ui.components.ClayIconTile
import com.petvision.app.ui.components.ClayProgressBar
import com.petvision.app.ui.components.PhotoInfoScreen
import com.petvision.app.ui.components.clay
import com.petvision.app.ui.theme.PoppinsFontFamily

/*
 * Daily Quiz (Figma "QUIZ AND ACTIVITIES"), in the app's clay style:
 * intro photo card → one question at a time with instant feedback → score summary.
 * Quiz logic is unchanged: QuizRepository.getRandomDailyQuiz(), one point per
 * correct answer, Try Again draws a new mixed set.
 */

private val QuizBlue = Color(0xFFB1D7FD)
private val QuizInk = Color(0xFF181712)
private val QuizMuted = Color(0xFF181712)
private val QuestionYellow = Color(0xFFFFE14F)
// Quiz cards use the palette blue instead of white (Figma "This or That" frame);
// the selected answer turns white so it stands out from the blue options.
private val QuizCardBlue = Color(0xFFD2E8FF)
private val SelectedBlue = Color.White
private val AccentBlue = Color(0xFF135496)
private val CorrectGreen = Color(0xFF2E9D5B)
private val CorrectTint = Color(0xFFDDF3E2)
private val WrongRed = Color(0xFFD0394F)
private val WrongTint = Color(0xFFFFE0E3)
private val ScoreOrange = Color(0xFFF86F03)

private enum class QuizStage { INTRO, QUESTION, RESULT }

@Composable
fun QuizScreen(onBack: () -> Unit) {

    var questions by remember { mutableStateOf(QuizRepository.getRandomDailyQuiz()) }
    var stage by remember { mutableStateOf(QuizStage.INTRO) }
    var currentQuestionIndex by remember { mutableIntStateOf(0) }
    var selectedAnswerIndex by remember { mutableStateOf<Int?>(null) }
    var answerSubmitted by remember { mutableStateOf(false) }
    var score by remember { mutableIntStateOf(0) }
    // true/false per answered question, for the result summary.
    val answerResults = remember { mutableStateListOf<Boolean>() }

    fun startNewQuiz() {
        questions = QuizRepository.getRandomDailyQuiz()
        currentQuestionIndex = 0
        selectedAnswerIndex = null
        answerSubmitted = false
        score = 0
        answerResults.clear()
        stage = QuizStage.QUESTION
    }

    when (stage) {

        QuizStage.INTRO ->
            PhotoInfoScreen(
                photoRes = R.drawable.quiz_intro,
                morePhotos = listOf(R.drawable.quiz_intro_2),
                photoDescription = "Dog and cat sitting together",
                title = "Quiz",
                body = "Choose the best answer from the given choices.",
                onBack = onBack,
                onButtonClick = { stage = QuizStage.QUESTION }
            )

        QuizStage.QUESTION -> {

            if (questions.isEmpty()) {
                EmptyQuizContent(onBack = onBack)
                return
            }

            val question = questions[currentQuestionIndex]

            QuizQuestionContent(
                question = question,
                questionIndex = currentQuestionIndex,
                totalQuestions = questions.size,
                score = score,
                selectedAnswerIndex = selectedAnswerIndex,
                answerSubmitted = answerSubmitted,
                onClose = onBack,
                onAnswerSelected = { index -> if (!answerSubmitted) selectedAnswerIndex = index },
                onSubmit = {
                    val selected = selectedAnswerIndex
                    if (selected != null && !answerSubmitted) {
                        val correct = selected == question.correctAnswerIndex
                        if (correct) score++
                        answerResults.add(correct)
                        answerSubmitted = true
                    }
                },
                onNext = {
                    if (currentQuestionIndex < questions.lastIndex) {
                        currentQuestionIndex++
                        selectedAnswerIndex = null
                        answerSubmitted = false
                    } else {
                        stage = QuizStage.RESULT
                    }
                }
            )
        }

        QuizStage.RESULT ->
            QuizResultContent(
                score = score,
                totalQuestions = questions.size,
                answerResults = answerResults,
                onTryAgain = { startNewQuiz() },
                onBack = onBack
            )
    }
}

/* ------------------------------------------------------------------ */
/* Question                                                            */
/* ------------------------------------------------------------------ */

@Composable
private fun QuizQuestionContent(
    question: QuizQuestion,
    questionIndex: Int,
    totalQuestions: Int,
    score: Int,
    selectedAnswerIndex: Int?,
    answerSubmitted: Boolean,
    onClose: () -> Unit,
    onAnswerSelected: (Int) -> Unit,
    onSubmit: () -> Unit,
    onNext: () -> Unit
) {

    val answeredCount = questionIndex + if (answerSubmitted) 1 else 0
    val isCorrect = answerSubmitted && selectedAnswerIndex == question.correctAnswerIndex

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp)
    ) {

        Spacer(Modifier.height(16.dp))

        // Top bar: close, progress label, score chip.
        Row(verticalAlignment = Alignment.CenterVertically) {

            ClayBackButton(onBack = onClose, onClickLabel = "Close quiz")

            Column(modifier = Modifier.weight(1f).padding(horizontal = 14.dp)) {
                Text(
                    "Daily Quiz",
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 19.sp),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    "Question ${questionIndex + 1} of $totalQuestions",
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 14.sp),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Box(
                modifier =
                    Modifier
                        .clay(shape = ClayDefaults.PillShape, color = MaterialTheme.colorScheme.surface, depth = ClayDepth.Soft)
                        .padding(horizontal = 14.dp, vertical = 8.dp)
            ) {
                Text(
                    "⭐ $score",
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp),
                    color = ScoreOrange
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        ClayProgressBar(
            progress = answeredCount.toFloat() / totalQuestions.coerceAtLeast(1),
            color = CorrectGreen,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(18.dp))

        // Question card.
        ClayCard(color = QuestionYellow, shape = RoundedCornerShape(28.dp), modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(20.dp)) {
                Box(
                    modifier =
                        Modifier
                            .clay(shape = ClayDefaults.PillShape, color = Color.White.copy(alpha = 0.92f), depth = ClayDepth.Soft)
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                ) {
                    Text(
                        // Generic tag: some questions' petType doesn't match their wording.
                        "🐾 Pet vision",
                        style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 13.sp),
                        color = QuizInk
                    )
                }
                Spacer(Modifier.height(10.dp))
                Text(
                    question.question,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 21.sp, lineHeight = 29.sp),
                    color = QuizInk
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        question.options.forEachIndexed { index, option ->
            QuizAnswerCard(
                letter = ('A' + index).toString(),
                text = option,
                selected = selectedAnswerIndex == index,
                submitted = answerSubmitted,
                correct = index == question.correctAnswerIndex,
                onClick = { onAnswerSelected(index) }
            )
            Spacer(Modifier.height(10.dp))
        }

        AnimatedVisibility(visible = answerSubmitted, enter = expandVertically() + fadeIn()) {
            QuizFeedbackCard(
                isCorrect = isCorrect,
                correctAnswer = "${'A' + question.correctAnswerIndex}. ${question.options[question.correctAnswerIndex]}",
                explanation = question.explanation,
                modifier = Modifier.padding(top = 4.dp, bottom = 10.dp)
            )
        }

        Spacer(Modifier.height(8.dp))

        if (answerSubmitted) {
            ClayButton(
                onClick = onNext,
                containerColor = AccentBlue,
                modifier = Modifier.fillMaxWidth().height(54.dp)
            ) {
                Text(
                    if (questionIndex == totalQuestions - 1) "See my score" else "Next question",
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                )
                ChevronIcon(modifier = Modifier.padding(start = 8.dp))
            }
        } else {
            ClayButton(
                onClick = onSubmit,
                enabled = selectedAnswerIndex != null,
                containerColor = CorrectGreen,
                modifier = Modifier.fillMaxWidth().height(54.dp)
            ) {
                Text(
                    "Submit",
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp)
                )
            }
        }

        Spacer(Modifier.height(32.dp))
    }
}

@Composable
private fun QuizAnswerCard(
    letter: String,
    text: String,
    selected: Boolean,
    submitted: Boolean,
    correct: Boolean,
    onClick: () -> Unit
) {

    val showCorrect = submitted && correct
    val showWrong = submitted && selected && !correct
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f

    val container by animateColorAsState(
        when {
            showCorrect -> if (isDark) Color(0xFF1E4D32) else CorrectTint
            showWrong -> if (isDark) Color(0xFF641E2B) else WrongTint
            selected -> if (isDark) MaterialTheme.colorScheme.primaryContainer else SelectedBlue
            else -> if (isDark) MaterialTheme.colorScheme.surface else QuizCardBlue
        },
        label = "answerContainer"
    )

    val badgeColor =
        when {
            showCorrect -> CorrectGreen
            showWrong -> WrongRed
            selected -> if (isDark) MaterialTheme.colorScheme.primary else AccentBlue
            else -> if (isDark) MaterialTheme.colorScheme.surfaceVariant else Color(0xFFEFF4FA)
        }

    // After submitting, unrelated options fade back so the result stands out.
    val alpha by animateFloatAsState(if (submitted && !showCorrect && !showWrong) 0.55f else 1f, label = "answerAlpha")

    ClayCard(
        onClick = onClick,
        enabled = !submitted,
        color = container,
        border = if (selected && !submitted && !isDark) BorderStroke(2.dp, AccentBlue) else null,
        depth = if (selected || showCorrect) ClayDepth.Pressed else ClayDepth.Soft,
        shape = RoundedCornerShape(22.dp),
        modifier = Modifier.fillMaxWidth().graphicsLayer { this.alpha = alpha }
    ) {
        Row(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp), verticalAlignment = Alignment.CenterVertically) {
            ClayIconTile(color = badgeColor, shape = CircleShape, modifier = Modifier.size(38.dp)) {
                Text(
                    when {
                        showCorrect -> "✓"
                        showWrong -> "✕"
                        else -> letter
                    },
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 16.sp),
                    color = when {
                        showCorrect -> Color.White
                        showWrong -> Color.White
                        selected -> if (isDark) MaterialTheme.colorScheme.onPrimary else Color.White
                        else -> if (isDark) MaterialTheme.colorScheme.onSurfaceVariant else QuizMuted
                    }
                )
            }
            Text(
                text,
                style =
                    TextStyle(
                        fontFamily = PoppinsFontFamily,
                        fontWeight = if (selected || showCorrect) FontWeight.SemiBold else FontWeight.Normal,
                        fontSize = 16.sp,
                        lineHeight = 23.sp
                    ),
                color = if (isDark) MaterialTheme.colorScheme.onSurface else QuizInk,
                modifier = Modifier.weight(1f).padding(start = 14.dp)
            )
        }
    }
}

@Composable
private fun QuizFeedbackCard(
    isCorrect: Boolean,
    correctAnswer: String,
    explanation: String,
    modifier: Modifier = Modifier
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    ClayCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = if (isDark) MaterialTheme.colorScheme.surface else QuizCardBlue
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                if (isCorrect) "Correct! 🎉" else "Not quite 🐾",
                style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 19.sp),
                color = if (isCorrect) CorrectGreen else WrongRed
            )
            Text(
                "Correct answer: $correctAnswer",
                style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, lineHeight = 22.sp),
                color = CorrectGreen,
                modifier = Modifier.padding(top = 6.dp)
            )
            Text(
                explanation,
                style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 15.sp, lineHeight = 22.sp),
                color = if (isDark) MaterialTheme.colorScheme.onSurfaceVariant else QuizInk,
                modifier = Modifier.padding(top = 6.dp)
            )
        }
    }
}

/* ------------------------------------------------------------------ */
/* Result                                                              */
/* ------------------------------------------------------------------ */

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun QuizResultContent(
    score: Int,
    totalQuestions: Int,
    answerResults: List<Boolean>,
    onTryAgain: () -> Unit,
    onBack: () -> Unit
) {

    val percentage = if (totalQuestions > 0) score.toFloat() / totalQuestions else 0f
    val stars = when {
        percentage >= 0.9f -> 3
        percentage >= 0.6f -> 2
        percentage > 0f -> 1
        else -> 0
    }
    val (title, message) =
        when {
            percentage >= 0.9f -> "Pet Vision Expert!" to "Amazing! You really know how pets see the world."
            percentage >= 0.7f -> "Great Job!" to "You know a lot about pet vision. Keep it up!"
            percentage >= 0.5f -> "Nice Work!" to "Good effort! Review the lessons and try again."
            else -> "Keep Learning!" to "Every quiz teaches something new. Try another round!"
        }

    // Animate the score ring filling up.
    var started by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { started = true }
    val ringProgress by animateFloatAsState(if (started) percentage else 0f, animationSpec = tween(900), label = "scoreRing")

    Column(
        modifier =
            Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(Modifier.height(48.dp))

        Text(
            "You completed today's mixed Pet Vision Quiz!",
            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 25.sp, lineHeight = 33.sp),
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(22.dp))

        val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
        val resultMuted = if (isDark) MaterialTheme.colorScheme.onSurfaceVariant else QuizMuted

        ClayCard(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(30.dp),
            color = if (isDark) MaterialTheme.colorScheme.surface else QuizCardBlue
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    "Your Score",
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp),
                    color = ScoreOrange
                )

                Spacer(Modifier.height(12.dp))

                Box(contentAlignment = Alignment.Center, modifier = Modifier.size(150.dp)) {
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val strokeWidth = 16.dp.toPx()
                        drawArc(
                            color = Color(0xFFE6EEF7),
                            startAngle = -90f,
                            sweepAngle = 360f,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                        drawArc(
                            color = CorrectGreen,
                            startAngle = -90f,
                            sweepAngle = 360f * ringProgress,
                            useCenter = false,
                            style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                        )
                    }
                    Text(
                        "$score/$totalQuestions",
                        style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 34.sp),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }

                Spacer(Modifier.height(12.dp))

                Text(
                    "★".repeat(stars) + "☆".repeat(3 - stars),
                    style = TextStyle(fontSize = 30.sp, letterSpacing = 4.sp),
                    color = Color(0xFFF5B301)
                )

                Text(
                    title,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 23.sp),
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(top = 6.dp)
                )
                Text(
                    message,
                    style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 15.sp, lineHeight = 22.sp),
                    color = resultMuted,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp)
                )

                if (answerResults.isNotEmpty()) {
                    Spacer(Modifier.height(16.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        answerResults.forEachIndexed { index, correct ->
                            ClayIconTile(
                                color = if (correct) CorrectTint else WrongTint,
                                shape = CircleShape,
                                modifier = Modifier.size(30.dp)
                            ) {
                                Text(
                                    if (correct) "✓" else "✕",
                                    style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 13.sp),
                                    color = if (correct) CorrectGreen else WrongRed
                                )
                            }
                        }
                    }
                    Text(
                        "Your answers, question by question",
                        style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 13.sp),
                        color = resultMuted,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }

        Spacer(Modifier.height(24.dp))

        ClayButton(
            onClick = onTryAgain,
            containerColor = QuestionYellow,
            contentColor = Color(0xFF135496),
            modifier = Modifier.fillMaxWidth().height(54.dp)
        ) {
            Text("Try Again", style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp))
        }

        Spacer(Modifier.height(12.dp))

        ClayButton(
            onClick = onBack,
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxWidth().height(54.dp)
        ) {
            Text("Back to Quiz & Activities", style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp))
        }

        Spacer(Modifier.height(36.dp))
    }
}

@Composable
private fun EmptyQuizContent(onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("📚", style = TextStyle(fontSize = 56.sp))
        Text(
            "Quiz unavailable",
            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 22.sp),
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(top = 12.dp)
        )
        Text(
            "No questions are currently available for the Daily Quiz.",
            style = TextStyle(fontFamily = PoppinsFontFamily, fontSize = 14.sp),
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(top = 6.dp, bottom = 20.dp)
        )
        ClayButton(onClick = onBack, containerColor = AccentBlue, modifier = Modifier.width(220.dp).height(50.dp)) {
            Text("Back", style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.SemiBold, fontSize = 17.sp))
        }
    }
}
