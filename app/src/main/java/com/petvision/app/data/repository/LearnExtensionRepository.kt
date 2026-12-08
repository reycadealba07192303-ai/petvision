package com.petvision.app.data.repository

import com.petvision.app.data.model.LearnExtension
import com.petvision.app.data.model.MythFactItem

object LearnExtensionRepository {

    private val extensions =
        listOf(

            LearnExtension(
                topicId = "dog_color",
                mythsAndFacts =
                    listOf(
                        MythFactItem(
                            myth = "Dogs see only in black and white.",
                            fact = "Dogs can discriminate colors, but their color system differs from normal human trichromatic vision."
                        ),
                        MythFactItem(
                            myth = "Dogs see every object exactly the same way humans do, only less colorful.",
                            fact = "Reduced red-green discrimination can make some colors that look very different to humans appear much less distinct to dogs."
                        )
                    ),
                practicalTips =
                    listOf(
                        "When choosing toys that need to stand out visually, blue or yellow-like colors may provide more useful contrast than red or green.",
                        "Consider the color of the background as well as the color of the object.",
                        "Do not assume a bright red object is visually obvious to a dog simply because it is obvious to a human."
                    )
            ),

            LearnExtension(
                topicId = "dog_acuity",
                mythsAndFacts =
                    listOf(
                        MythFactItem(
                            myth = "Lower visual acuity means dogs have poor vision.",
                            fact = "Visual acuity measures fine-detail resolution only. Dogs use many other visual and nonvisual cues effectively."
                        ),
                        MythFactItem(
                            myth = "All dogs have exactly the same visual acuity.",
                            fact = "Visual performance can vary with the individual animal, eye health, environment and testing conditions."
                        )
                    ),
                practicalTips =
                    listOf(
                        "Use sufficiently large and distinct visual cues when teaching tasks from a distance.",
                        "Avoid relying entirely on fine visual details when communicating with a dog.",
                        "Combine visual cues with position, movement, sound or other appropriate signals when needed."
                    )
            ),

            LearnExtension(
                topicId = "dog_low_light",
                mythsAndFacts =
                    listOf(
                        MythFactItem(
                            myth = "Dogs can see perfectly in total darkness.",
                            fact = "Low-light adaptations improve usefulness under dim illumination, but vision still depends on available light."
                        ),
                        MythFactItem(
                            myth = "Better low-light sensitivity means sharper vision at night.",
                            fact = "Light sensitivity and fine-detail resolution are different visual properties."
                        )
                    ),
                practicalTips =
                    listOf(
                        "Provide some environmental lighting in areas where a dog needs to navigate safely.",
                        "Avoid assuming that an animal can see every obstacle simply because dogs are adapted to lower-light conditions.",
                        "Older animals or animals with eye problems may perform very differently from healthy young adults."
                    )
            ),

            LearnExtension(
                topicId = "dog_motion",
                mythsAndFacts =
                    listOf(
                        MythFactItem(
                            myth = "Dogs are always better than humans at every kind of motion detection.",
                            fact = "Motion perception depends on the specific task, stimulus and testing conditions."
                        ),
                        MythFactItem(
                            myth = "Movement and visual acuity measure the same thing.",
                            fact = "Motion processing and fine-detail resolution are different aspects of vision."
                        )
                    ),
                practicalTips =
                    listOf(
                        "Movement can make a visual cue more noticeable, but it should be used consistently during training.",
                        "Fast-moving objects can encourage strong attention or pursuit behavior, so consider the situation and environment.",
                        "Do not treat motion sensitivity as a substitute for testing whether an animal can distinguish a stationary object."
                    )
            ),

            LearnExtension(
                topicId = "cat_color",
                mythsAndFacts =
                    listOf(
                        MythFactItem(
                            myth = "Cats see the world only in gray.",
                            fact = "Behavioral evidence supports meaningful feline color discrimination, although it differs from normal human color vision."
                        ),
                        MythFactItem(
                            myth = "Scientists know exactly what every color looks like to a cat.",
                            fact = "Research supports important properties of feline spectral sensitivity, but an RGB phone display cannot reproduce subjective feline perception exactly."
                        )
                    ),
                practicalTips =
                    listOf(
                        "Choose toys using contrast as well as color rather than relying on bright human-visible colors alone.",
                        "Blue and yellow-like contrasts may be more useful than assuming red or green will be highly distinctive.",
                        "Remember that brightness, texture and movement can also influence how noticeable an object is."
                    )
            ),

            LearnExtension(
                topicId = "cat_acuity",
                mythsAndFacts =
                    listOf(
                        MythFactItem(
                            myth = "Cats have perfect sharp vision at every distance.",
                            fact = "Feline visual acuity depends on viewing conditions and should not be represented by one universal value."
                        ),
                        MythFactItem(
                            myth = "If a cat does not react to a distant object, it cannot see it.",
                            fact = "Visibility, attention, contrast, movement and motivation can all influence behavior."
                        )
                    ),
                practicalTips =
                    listOf(
                        "Use clear, reasonably sized visual cues rather than very fine details.",
                        "Consider viewing distance and lighting when placing visually important objects.",
                        "Behavior alone should not be used to diagnose vision problems; suspected eye problems require professional assessment."
                    )
            ),

            LearnExtension(
                topicId = "cat_low_light",
                mythsAndFacts =
                    listOf(
                        MythFactItem(
                            myth = "Cats can see in complete darkness.",
                            fact = "Cats are strongly adapted to dim illumination, but their eyes still require incoming light."
                        ),
                        MythFactItem(
                            myth = "Night vision means every object appears as clearly as it would during daytime.",
                            fact = "Low-light sensitivity does not imply identical color, contrast or fine-detail performance."
                        )
                    ),
                practicalTips =
                    listOf(
                        "Leave safe visual pathways when cats move through dim indoor environments.",
                        "A small amount of environmental light can still be useful, especially around obstacles and height changes.",
                        "Do not assume an older cat has the same low-light performance as a healthy younger animal."
                    )
            ),

            LearnExtension(
                topicId = "cat_motion",
                mythsAndFacts =
                    listOf(
                        MythFactItem(
                            myth = "Cats respond only to movement and ignore stationary visual information.",
                            fact = "Motion is important, but cats also use form, contrast, depth and other visual information."
                        ),
                        MythFactItem(
                            myth = "Every moving object will trigger the same response.",
                            fact = "Behavior depends on factors including speed, direction, context, previous experience and motivation."
                        )
                    ),
                practicalTips =
                    listOf(
                        "Interactive toys can use movement to attract attention, but play should remain safe and controlled.",
                        "Vary movement rather than constantly moving toys at maximum speed.",
                        "Allow opportunities for the cat to visually track, approach and complete the play sequence."
                    )
            )
        )

    fun getExtension(
        topicId: String
    ): LearnExtension? {

        return extensions.firstOrNull {
            it.topicId == topicId
        }
    }
}