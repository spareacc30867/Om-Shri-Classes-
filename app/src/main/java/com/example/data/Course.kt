package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

data class Course(
    val id: Int,
    val title: String,
    val description: String,
    val fullDescription: String,
    val benefits: List<String>,
    val categories: List<String>,
    val approxDuration: String,
    val difficulty: String // e.g. "Beginner" or "Advanced"
)

object CourseProvider {
    val categories = listOf(
        "All",
        "Beginner",
        "Advanced",
        "Specialization",
        "Western Wear",
        "Indian Wear",
        "Accessories"
    )

    val courses = listOf(
        Course(
            id = 1,
            title = "Basic to Advanced Tailoring",
            description = "Complete masterclass starting from sewing basics to advanced designer dressmaking.",
            fullDescription = "Our flagship course. Perfect for absolute beginners and homemakers. You'll progress from understanding your sewing machine to crafting complex boutique garments. Under Parul Ben's expert eye, master accurate measurements and flawless fits.",
            benefits = listOf(
                "Precise measurement taking guide",
                "Drafting & pattern cutting secrets",
                "Advanced seams & pocket finishes",
                "Handicraft stitching & invisible zippers"
            ),
            categories = listOf("Beginner", "Advanced", "Indian Wear"),
            approxDuration = "4 Months",
            difficulty = "Beginner to Pro"
        ),
        Course(
            id = 2,
            title = "Cutting & Stitching",
            description = "Master professional garment drafting, premium cutting layouts, and neat sewing techniques.",
            fullDescription = "Learn the science of precise fabric layout and expert cutting. Eliminate fabric wastage and ensure seamless stitches. Great for students wanting to lay a solid foundation in textile creation.",
            benefits = listOf(
                "Fabric bias understanding",
                "Clean sewing straight lines and curves",
                "Neckline finish & collar piping",
                "Troubleshooting machine tension"
            ),
            categories = listOf("Beginner", "Indian Wear"),
            approxDuration = "2 Months",
            difficulty = "Beginner"
        ),
        Course(
            id = 3,
            title = "Designer Blouse Making",
            description = "Specialized course in luxury princess cut, Sabyasachi styles, padded, and halter-neck blouses.",
            fullDescription = "The ultimate specialized module for boutique owners. Focuses on premium fitting blouses like princess-cuts, single/double katori styles, designer backs, padded structures, and high-fashion backless patterns.",
            benefits = listOf(
                "Princess-cut & double puff sleeves",
                "Chic backless, halter, and boat-neck patterns",
                "Applying professional lining and padding",
                "Premium dori & tassel crafting"
            ),
            categories = listOf("Advanced", "Specialization", "Indian Wear"),
            approxDuration = "3 Months",
            difficulty = "Advanced"
        ),
        Course(
            id = 4,
            title = "Dress Making",
            description = "Learn trendy Anarkalis, designer Kurtis, Patiala salwars, and modern palazzo sets.",
            fullDescription = "A core indian wear journey. Design, draft, cut, and stitch the full spectrum of suits. Learn how to convert simple raw fabrics into stunning traditional ensembles.",
            benefits = listOf(
                "A-line, flared, and umbrella cuts",
                "Chic neck patterns (Boat, Queen Anne, Mandarin)",
                "Neat pocket inserts and lining integration",
                "Elegant lace and border application code"
            ),
            categories = listOf("Advanced", "Indian Wear"),
            approxDuration = "3.5 Months",
            difficulty = "Intermediate"
        ),
        Course(
            id = 5,
            title = "Western Wear Designing",
            description = "Create modern tops, jumpsuits, skirts, styling, and premium boutique one-piece dresses.",
            fullDescription = "Unleash contemporary aesthetics. Acquire advanced skills to sew perfectly tailored western dresses, high-waist skirts, and modern collar shirts from scratch.",
            benefits = listOf(
                "Trendy casual & evening wear drafting",
                "Custom buttonholing and collar collar inserts",
                "Creating sleek jumpsuits & skirts",
                "Working with stretchable & premium satin fabrics"
            ),
            categories = listOf("Western Wear", "Advanced"),
            approxDuration = "3 Months",
            difficulty = "Advanced"
        ),
        Course(
            id = 6,
            title = "Sewing Machine Training",
            description = "Comprehensive module on machine maintenance, threading, oiling, and stitching guide.",
            fullDescription = "Remove the fear of sewing hardware. Understand both domestic black machines and industrial high-speed power machines. Learn cleaning, tension adjustment, and error self-correction.",
            benefits = listOf(
                "Oiling & parts alignment guide",
                "Stitch pattern mastery & bobbin winding",
                "Using optional designer presser feet (ruffler, binder)",
                "Basic motor sewing machine safety rules"
            ),
            categories = listOf("Beginner", "Accessories"),
            approxDuration = "1 Month",
            difficulty = "Beginner"
        ),
        Course(
            id = 7,
            title = "Boutique Management Basics",
            description = "Learn how to calculate costs, source luxury fabrics, handle premium clients, and start a boutique.",
            fullDescription = "Transition from a tailor to an entrepreneur. Get Parul Ben's personal business blueprint. Learn pricing models, fabric wholesalers in Surat, how to hire assistants, and master high-value customer retention.",
            benefits = listOf(
                "Wholesale market fabric sourcing inside Surat",
                "Accurate pricing structures & margin templates",
                "Client measurement ledger setup",
                "Effective social media boutique promotion"
            ),
            categories = listOf("Specialization"),
            approxDuration = "1.5 Months",
            difficulty = "Intermediate"
        ),
        Course(
            id = 8,
            title = "Professional Finishing Techniques",
            description = "Master premium boutique-level finishes, invisible seams, lining, and professional presswork.",
            fullDescription = "Elevate ordinary stitching to elite retail garments. This specialized module focuses entirely on the micro-details: invisible zippers, blind piping, luxury bias binding, and high-quality interlining.",
            benefits = listOf(
                "Invisible hook-and-eye and zipper styling",
                "Smooth bias-binding raw edge necklines",
                "Ironing directions for flawless outer silhouettes",
                "Premium overlocking & thread clipping discipline"
            ),
            categories = listOf("Advanced", "Specialization", "Accessories"),
            approxDuration = "1.5 Months",
            difficulty = "Advanced"
        )
    )
}
