package com.petvision.app.data.repository

import com.petvision.app.data.model.LearningReference
import com.petvision.app.data.model.LearningSection
import com.petvision.app.data.model.LearningTopic
import com.petvision.app.data.model.PetType

object LearnContentRepository {

    private val topics =
        listOf(

            /*
             * -------------------------------------------------
             * DOG
             * -------------------------------------------------
             */

            LearningTopic(
                id = "dog_color",
                petType = PetType.DOG,
                emoji = "🎨",
                title = "Color Perception",
                summary =
                    "Learn why dogs perceive colors differently from humans.",
                introduction =
                    "Dogs do not see the world only in black and white. Research supports dichromatic color vision, meaning their color discrimination is based primarily on two cone classes rather than the three used by normal human trichromatic vision.",
                sections =
                    listOf(

                        LearningSection(
                            title =
                                "Dichromatic Vision",
                            content =
                                "Behavioral research indicates that dogs possess two classes of cone photopigments. Their color experience therefore differs substantially from normal human color vision."
                        ),

                        LearningSection(
                            title =
                                "Which Colors Differ?",
                            content =
                                "Red-green differences that are obvious to many humans can be much less distinctive to dogs. Blue and yellow-like differences generally remain more useful for chromatic discrimination."
                        ),

                        LearningSection(
                            title =
                                "Not Black and White",
                            content =
                                "A common misconception is that dogs see only shades of gray. Dogs are capable of color discrimination, but the range and organization of those colors differs from human trichromatic vision."
                        ),

                        LearningSection(
                            title =
                                "Pet Vision Simulation",
                            content =
                                "The Dog Vision camera in this application reduces red-green separation while preserving stronger blue/yellow-like differences. This is an educational RGB approximation and not an exact reconstruction of a dog's subjective perception."
                        )
                    ),
                keyTakeaways =
                    listOf(
                        "Dogs have research-supported dichromatic color vision.",
                        "Their color discrimination differs from normal human trichromatic vision.",
                        "Red-green distinctions can be substantially reduced.",
                        "Dogs do not see exclusively in black and white.",
                        "Pet Vision's RGB transformation remains an educational approximation."
                    ),
                references =
                    listOf(

                        LearningReference(
                            authors =
                                "Neitz, Geist & Jacobs",
                            year =
                                1989,
                            title =
                                "Color vision in the dog",
                            source =
                                "Visual Neuroscience",
                            identifier =
                                "PMID: 2487095"
                        ),

                        LearningReference(
                            authors =
                                "Byosiere et al.",
                            year =
                                2018,
                            title =
                                "What do dogs (Canis familiaris) see? A review of vision in dogs and implications for cognition research",
                            source =
                                "Psychonomic Bulletin & Review",
                            identifier =
                                "PMID: 29143248"
                        )
                    )
            ),

            LearningTopic(
                id = "dog_acuity",
                petType = PetType.DOG,
                emoji = "👁️",
                title = "Visual Acuity",
                summary =
                    "Explore how clearly dogs resolve visual detail.",
                introduction =
                    "Visual acuity describes the ability to resolve fine spatial detail. Canine vision is generally less optimized for fine detail than normal human vision, although performance varies with conditions and individual animals.",
                sections =
                    listOf(

                        LearningSection(
                            title =
                                "Fine Detail",
                            content =
                                "Dogs generally resolve less fine visual detail than humans with normal visual acuity. This does not mean their vision is poor overall; different visual systems emphasize different capabilities."
                        ),

                        LearningSection(
                            title =
                                "Distance Matters",
                            content =
                                "An object that appears sharply detailed to a human may provide less fine spatial information to a dog, especially at greater distances."
                        ),

                        LearningSection(
                            title =
                                "Vision Is More Than Sharpness",
                            content =
                                "Acuity is only one component of vision. Light sensitivity, field of view, movement, contrast and color discrimination also contribute to how an animal interacts with its surroundings."
                        ),

                        LearningSection(
                            title =
                                "Current Simulation Limit",
                            content =
                                "The current Pet Vision camera primarily approximates differences in color discrimination. It does not currently reduce image resolution to claim an exact simulation of canine visual acuity."
                        )
                    ),
                keyTakeaways =
                    listOf(
                        "Visual acuity refers to the ability to resolve fine detail.",
                        "Canine visual acuity is generally lower than normal human acuity.",
                        "Lower acuity does not mean that dogs have ineffective vision.",
                        "Pet Vision does not yet claim to reproduce canine acuity."
                    ),
                references =
                    listOf(

                        LearningReference(
                            authors =
                                "Miller & Murphy",
                            year =
                                1995,
                            title =
                                "Vision in dogs",
                            source =
                                "Journal of the American Veterinary Medical Association",
                            identifier =
                                "PMID: 7493905"
                        ),

                        LearningReference(
                            authors =
                                "Byosiere et al.",
                            year =
                                2018,
                            title =
                                "What do dogs (Canis familiaris) see?",
                            source =
                                "Psychonomic Bulletin & Review",
                            identifier =
                                "PMID: 29143248"
                        )
                    )
            ),

            LearningTopic(
                id = "dog_low_light",
                petType = PetType.DOG,
                emoji = "🌙",
                title = "Low-Light Vision",
                summary =
                    "Discover why canine vision performs differently in dim environments.",
                introduction =
                    "The canine visual system includes adaptations that support useful vision in lower-light environments. This reflects a different balance of visual capabilities from the human visual system.",
                sections =
                    listOf(

                        LearningSection(
                            title =
                                "Dim Environments",
                            content =
                                "Dogs can function effectively under lighting conditions that provide less visual information to humans. Their visual system places greater emphasis on sensitivity under dim illumination."
                        ),

                        LearningSection(
                            title =
                                "A Biological Trade-Off",
                            content =
                                "Visual systems involve trade-offs. Stronger low-light sensitivity does not automatically imply greater fine-detail resolution or richer color discrimination."
                        ),

                        LearningSection(
                            title =
                                "Brightness Is Not Color",
                            content =
                                "Light sensitivity and color perception are separate characteristics. A dog can perform well in dim conditions while still having a dichromatic color system."
                        ),

                        LearningSection(
                            title =
                                "Current Simulation Limit",
                            content =
                                "Pet Vision currently does not attempt to brighten dark scenes and claim that the result reproduces canine night vision. Doing so would require a separate scientifically justified model."
                        )
                    ),
                keyTakeaways =
                    listOf(
                        "Dogs possess adaptations useful for vision under dim illumination.",
                        "Low-light sensitivity and visual acuity are different properties.",
                        "Low-light sensitivity and color vision are also separate properties.",
                        "The current camera model does not simulate canine night vision."
                    ),
                references =
                    listOf(

                        LearningReference(
                            authors =
                                "Miller & Murphy",
                            year =
                                1995,
                            title =
                                "Vision in dogs",
                            source =
                                "Journal of the American Veterinary Medical Association",
                            identifier =
                                "PMID: 7493905"
                        ),

                        LearningReference(
                            authors =
                                "Byosiere et al.",
                            year =
                                2018,
                            title =
                                "What do dogs (Canis familiaris) see?",
                            source =
                                "Psychonomic Bulletin & Review",
                            identifier =
                                "PMID: 29143248"
                        )
                    )
            ),

            LearningTopic(
                id = "dog_motion",
                petType = PetType.DOG,
                emoji = "⚡",
                title = "Motion Perception",
                summary =
                    "Understand why movement is an important—but complex—part of canine vision.",
                introduction =
                    "Movement is important to canine behavior, but claims that dogs universally outperform humans at all forms of motion detection should be treated carefully. Motion perception depends on the particular visual task being measured.",
                sections =
                    listOf(

                        LearningSection(
                            title =
                                "Movement Matters",
                            content =
                                "Moving visual information is behaviorally important for dogs and can strongly influence attention and interaction with objects, animals and people."
                        ),

                        LearningSection(
                            title =
                                "Avoid Simple Claims",
                            content =
                                "It is tempting to say that dogs simply detect motion better than humans. Research shows that motion perception is more complex, and performance depends on the type of motion task being tested."
                        ),

                        LearningSection(
                            title =
                                "Coherent Motion",
                            content =
                                "Experimental work on coherent motion has shown that dogs do not necessarily outperform humans in every controlled motion-detection task."
                        ),

                        LearningSection(
                            title =
                                "Current Simulation Limit",
                            content =
                                "The current Pet Vision camera does not alter moving objects differently from stationary objects. Motion-specific simulation would require its own validated model."
                        )
                    ),
                keyTakeaways =
                    listOf(
                        "Movement is behaviorally important to dogs.",
                        "Motion perception should not be reduced to a simple 'dogs are better' statement.",
                        "Performance depends on the visual task being studied.",
                        "Pet Vision does not yet simulate motion sensitivity."
                    ),
                references =
                    listOf(

                        LearningReference(
                            authors =
                                "Miller & Murphy",
                            year =
                                1995,
                            title =
                                "Vision in dogs",
                            source =
                                "Journal of the American Veterinary Medical Association",
                            identifier =
                                "PMID: 7493905"
                        ),

                        LearningReference(
                            authors =
                                "Byosiere et al.",
                            year =
                                2018,
                            title =
                                "What do dogs (Canis familiaris) see?",
                            source =
                                "Psychonomic Bulletin & Review",
                            identifier =
                                "PMID: 29143248"
                        )
                    )
            ),

            /*
             * -------------------------------------------------
             * CAT
             * -------------------------------------------------
             */

            LearningTopic(
                id = "cat_color",
                petType = PetType.CAT,
                emoji = "🎨",
                title = "Color Perception",
                summary =
                    "Learn what research suggests about feline color vision.",
                introduction =
                    "Domestic cats have a different spectral sensitivity from humans. Modern behavioral evidence strongly supports a mainly dichromatic interpretation, although the scientific literature contains historical disagreement about additional cone mechanisms.",
                sections =
                    listOf(

                        LearningSection(
                            title =
                                "Evidence for Dichromacy",
                            content =
                                "Neutral-point testing has provided strong behavioral evidence that domestic cats have dichromatic spectral sensitivity."
                        ),

                        LearningSection(
                            title =
                                "Cone Sensitivities",
                            content =
                                "Feline photopic receptor sensitivities have commonly been reported near shorter wavelengths around 460 nm and longer wavelengths around 560 nm."
                        ),

                        LearningSection(
                            title =
                                "Scientific Uncertainty",
                            content =
                                "Some earlier physiological studies reported evidence that could allow an additional photopic mechanism. Pet Vision therefore avoids claiming that every detail of feline color processing is completely settled."
                        ),

                        LearningSection(
                            title =
                                "Pet Vision Simulation",
                            content =
                                "The Cat Vision camera uses a reduced-color RGB approximation informed by the overall dichromatic interpretation. Its exact RGB coefficients are engineering choices that still require expert validation."
                        )
                    ),
                keyTakeaways =
                    listOf(
                        "Strong behavioral evidence supports feline dichromacy.",
                        "Feline spectral sensitivity differs from normal human trichromatic vision.",
                        "Historical studies have not been completely uniform.",
                        "The Cat Vision filter is an educational approximation."
                    ),
                references =
                    listOf(

                        LearningReference(
                            authors =
                                "Clark & Clark",
                            year =
                                2016,
                            title =
                                "Neutral point testing of color vision in the domestic cat",
                            source =
                                "Experimental Eye Research",
                            identifier =
                                "PMID: 27720709"
                        ),

                        LearningReference(
                            authors =
                                "Daw & Pearlman",
                            year =
                                1970,
                            title =
                                "Cat colour vision: evidence for more than one cone process",
                            source =
                                "The Journal of Physiology",
                            identifier =
                                "PMID: 5500987"
                        )
                    )
            ),

            LearningTopic(
                id = "cat_acuity",
                petType = PetType.CAT,
                emoji = "👁️",
                title = "Visual Acuity",
                summary =
                    "Explore how clearly cats can resolve fine patterns and detail.",
                introduction =
                    "Feline visual acuity is strongly influenced by testing conditions, including luminance, focus and experimental setup. Controlled studies therefore produce different estimates depending on methodology.",
                sections =
                    listOf(

                        LearningSection(
                            title =
                                "Resolving Detail",
                            content =
                                "Cats can resolve meaningful spatial detail, but their acuity should not be represented by a single universal number without considering the experimental conditions."
                        ),

                        LearningSection(
                            title =
                                "Testing Conditions Matter",
                            content =
                                "Research has shown that high luminance, high contrast, adequate viewing distance and sufficient time can substantially improve measured feline performance."
                        ),

                        LearningSection(
                            title =
                                "Individual Variation",
                            content =
                                "Focus, age, ocular health and experimental conditions can influence measured acuity. Results from one animal should not automatically be treated as identical for every cat."
                        ),

                        LearningSection(
                            title =
                                "Current Simulation Limit",
                            content =
                                "Pet Vision currently preserves the camera image resolution instead of attempting to impose an exact feline acuity limit."
                        )
                    ),
                keyTakeaways =
                    listOf(
                        "Feline visual acuity depends strongly on testing conditions.",
                        "Contrast, luminance and optical focus influence measured performance.",
                        "A single acuity value cannot describe every cat in every environment.",
                        "Pet Vision does not currently simulate feline acuity."
                    ),
                references =
                    listOf(

                        LearningReference(
                            authors =
                                "Clark & Clark",
                            year =
                                2013,
                            title =
                                "The effects of time, luminance, and high contrast targets: revisiting grating acuity in the domestic cat",
                            source =
                                "Experimental Eye Research",
                            identifier =
                                "PMID: 23978601"
                        )
                    )
            ),

            LearningTopic(
                id = "cat_low_light",
                petType = PetType.CAT,
                emoji = "🌙",
                title = "Low-Light Vision",
                summary =
                    "Discover why cats are strongly adapted to dim-light environments.",
                introduction =
                    "Cats possess visual adaptations that support effective behavior under low illumination. Their visual system reflects an evolutionary emphasis different from human daylight-oriented vision.",
                sections =
                    listOf(

                        LearningSection(
                            title =
                                "Seeing in Dim Conditions",
                            content =
                                "The feline visual system can remain useful under relatively low illumination, allowing cats to navigate and respond to environmental information when light is limited."
                        ),

                        LearningSection(
                            title =
                                "Sensitivity vs Detail",
                            content =
                                "Greater usefulness under dim illumination does not mean every visual feature becomes clearer. Spatial resolution, contrast and other visual properties still depend on lighting conditions."
                        ),

                        LearningSection(
                            title =
                                "Not Total Darkness",
                            content =
                                "Low-light vision should not be confused with seeing without light. Visual photoreceptors still require incoming light; darkness does not become magically visible."
                        ),

                        LearningSection(
                            title =
                                "Current Simulation Limit",
                            content =
                                "Pet Vision currently does not present an artificial brightness boost as exact feline night vision. A scientifically useful low-light simulation would need a separate validated model."
                        )
                    ),
                keyTakeaways =
                    listOf(
                        "Cats are well adapted to using visual information under dim illumination.",
                        "Low-light vision still requires light.",
                        "Sensitivity and image sharpness are different properties.",
                        "The current Cat Vision camera does not simulate night vision."
                    ),
                references =
                    listOf(

                        LearningReference(
                            authors =
                                "Clark & Clark",
                            year =
                                2013,
                            title =
                                "The effects of time, luminance, and high contrast targets: revisiting grating acuity in the domestic cat",
                            source =
                                "Experimental Eye Research",
                            identifier =
                                "PMID: 23978601"
                        )
                    )
            ),

            LearningTopic(
                id = "cat_motion",
                petType = PetType.CAT,
                emoji = "⚡",
                title = "Motion Perception",
                summary =
                    "See how movement contributes to feline visual behavior.",
                introduction =
                    "Motion-sensitive visual processing plays an important role in how cats use visual information during movement and interaction with their environment.",
                sections =
                    listOf(

                        LearningSection(
                            title =
                                "Motion as Visual Information",
                            content =
                                "Movement provides important cues about changes in the environment and can contribute to visually guided behavior."
                        ),

                        LearningSection(
                            title =
                                "Locomotion",
                            content =
                                "Experimental work has shown that reducing useful motion information can impair visually guided foot placement in cats even when other visual information remains available."
                        ),

                        LearningSection(
                            title =
                                "Different Visual Tasks",
                            content =
                                "Motion processing should not be treated as identical to pattern recognition, color perception or visual acuity. Different neural mechanisms contribute to different visual tasks."
                        ),

                        LearningSection(
                            title =
                                "Current Simulation Limit",
                            content =
                                "Pet Vision currently applies the same color transformation to moving and stationary portions of each frame. It does not yet model feline motion sensitivity."
                        )
                    ),
                keyTakeaways =
                    listOf(
                        "Motion cues contribute to visually guided feline behavior.",
                        "Motion processing is distinct from color and acuity.",
                        "Removing useful motion cues can affect locomotor performance.",
                        "The current Pet Vision model does not simulate motion sensitivity."
                    ),
                references =
                    listOf(

                        LearningReference(
                            authors =
                                "Visual locomotion researchers",
                            year =
                                2001,
                            title =
                                "Visual analysis and image motion in locomoting cats",
                            source =
                                "Experimental study",
                            identifier =
                                "PMID: 11285021"
                        )
                    )
            )
        )

    fun getTopicsForPet(
        petType: PetType
    ): List<LearningTopic> {

        return topics.filter {
            it.petType == petType
        }
    }

    fun getTopic(
        topicId: String
    ): LearningTopic? {

        return topics.firstOrNull {
            it.id == topicId
        }
    }
}