/*
 * Acadexa – Smart University Management System (ACADEXA)
 * WebsiteProfiles.java - Detailed teacher profiles for the public website
 *
 * Contains the real faculty profile information (biography, education,
 * experience, research interests, projects, awards, publications, contact)
 * used by the TeacherProfilePage. Profiles are stored in a Map and looked
 * up by id from the department content.
 *
 * OOP Concepts:
 * - Encapsulation: Data is set through setters
 * - Method Chaining: Fluent setter calls
 */

package ui;

import model.TeacherProfile;

import java.util.LinkedHashMap;
import java.util.Map;

public final class WebsiteProfiles {

    private static final Map<String, TeacherProfile> PROFILES = new LinkedHashMap<>();

    private WebsiteProfiles() {
    }

    static {
        buildProfiles();
    }

    /** Returns the detailed profile for the given id, or null. */
    public static TeacherProfile get(String id) {
        return PROFILES.get(id);
    }

    /**
     * Creates a profile and registers it in the map.
     */
    private static TeacherProfile prof(String id, String name, String designation, String email,
                                       String phone, String deptKey, String deptName,
                                       String workstation, String joining, String bio) {
        TeacherProfile p = new TeacherProfile(id, name, designation, email, deptName);
        p.setDepartmentKey(deptKey);
        p.setPhone(phone);
        p.setWorkstation(workstation);
        p.setJoiningDate(joining);
        p.setBiography(bio);
        PROFILES.put(id, p);
        return p;
    }

    private static void buildProfiles() {

        // ============ TEXTILE ENGINEERING (TE) ============

        // --- Burhan Uddin Banna (Head of Department) ---
        prof("banna", "Burhan Uddin Banna", "Assistant Professor",
             "bubanna@acadexa.edu", "+8801750698915", "TEX", "Textile Engineering (TE)",
             "AC-102, C-1", "July 16, 2017",
             "Burhan Uddin Banna is currently working as an “Assistant Professor” in the Department of "
             + "Textile Engineering at Acadexa (Acadexa), "
             + "Acadexa Avenue, University Town. Formerly, he had been working as a Lecturer in the same department "
             + "since April 23, 2017. Before joining Acadexa, he was an executive in the Knit dyeing and Fabric "
             + "dyeing division at NR Group, Jamirdia Master Bari, Valuka, Mymensing. In 2021, he achieved a "
             + "degree of Master of Science in Textile Engineering from Acadexa, which is affiliated with the "
             + "Acadexa University. Additionally, in 2015, he earned a degree of Bachelor of Science in Textile "
             + "Engineering from Acadexa. During his undergraduate studies, wet processing engineering was his "
             + "major subject. He has four publications in some different renowned journals. His primary research "
             + "interests are in natural dyeing, sustainable coloration, sustainable functionality, multifunctional "
             + "dyed products, dye synthesis, environmentally friendly bioproducts, eco-friendly effluent treatment "
             + "plants, etc.")
            .setEducation(new String[][]{
                {"Master of Science in Textile Engineering", "Textile Engineering", "Acadexa University", "Bangladesh", "2021"},
                {"Bachelor of Science in Textile Engineering", "Wet Process Engineering", "Acadexa University", "Bangladesh", "2015"}
            })
            .setExperience(new String[][]{
                {"Asst. Professor", "Acadexa", "University Town", "Sep 2023", "Present"},
                {"Lecturer", "Acadexa", "University Town", "Apr 2017", "Dec 2023"},
                {"Executive", "NR Group", "Jamirdia Master Bari, Valuka, Mymensing", "Dec 2016", "Apr 2017"}
            });

        // --- Md. Mahabub Hasan ---
        prof("mhasan", "Md. Mahabub Hasan", "Associate Professor",
             "mhasan@acadexa.edu", "01916146208", "TEX", "Textile Engineering (TE)",
             "AC-103, C-1", "January 07, 2019",
             "Md. Mahabub Hasan is currently working as an Associate Professor in Textile Engineering "
             + "Department at Acadexa (Acadexa), University Town. "
             + "He completed his B.Sc. in Textile Engineering in 2003 from College of Textile Engineering and "
             + "Technology, an affiliated college of Acadexa University. He received M.Sc. in Textile and "
             + "Clothing Materials in 2013 from Technical University, Germany under DAAD scholarship. He has the "
             + "experience to work in renowned textile industries in Bangladesh. He has also experience to work "
             + "as an Assistant Professor in Primeasia University, Banani and Bangladesh University of "
             + "Business and Technology, Mirpur, Bangladesh.")
            .setEducation(new String[][]{
                {"Master in Textile and Clothing Technology", "Textile Technology", "Technical University Dresden, TUD", "Germany", "2013"},
                {"B.Sc.", "Textile Technology", "Acadexa University", "Bangladesh", "2003"}
            })
            .setExperience(new String[][]{
                {"Associate Professor", "Acadexa", "University Town", "Jan 2019", "Present"},
                {"Assistant Professor", "Acadexa", "University Town", "Feb 2018", "Sep 2018"},
                {"Assistant Professor", "Bangladesh University of Business and Technology (BUBT)", "University Town", "Oct 2014", "Jan 2018"},
                {"Lecturer", "Primeasia University", "University Town", "Jan 2009", "Jun 2010"},
                {"Lecturer to Assistant Professor", "Primeasia University", "Banani", "Jan 2008", "Sep 2014"},
                {"Production Officer, Yarn & Knit dyeing unit", "Sinha Textile Group", "Narayanganj", "Aug 2005", "Dec 2007"}
            })
            .setInterests(new String[][]{
                {"Dyeing, Printing & Finishing", "Coloration of various types of fibers, yarns and fabrics using innovative methods and technology. Development of sustainable finishing technology for providing quality fabrics.", "To develop green technology or reduce the dyes and chemicals in the industry"},
                {"Technical Textiles", "To incorporate various types of materials for producing functional textiles.", "Medical textiles, textile composite, smart textile, intelligent textile and many more."}
            })
            .setSupervisions(new String[][]{
                {"MSc", "Chemical-Free pretreatment of Knitted Cotton Fabric for Optimum Dyeing Performance", "Mehedy Hasan", "Greener Coloration Technology", "Completed"},
                {"MSc", "Investigating comfort properties of denim fabric based on the structure of Coolmax® fiber", "Imtiaz Shahriar", "Functional Textiles", "Completed"}
            })
            .setProjects(new String[][]{
                {"Development of 3D glass fabric", "Developed 3D glass fabric in warp knitting machine for the use of different functional purposes", "TU Dresden", "Apr 2013", "Jul 2013", "Completed", "Prof. Krzywinski, TU Dresden"},
                {"Chitosan yarn development for medical purpose", "Development of chitosan yarn by wet spinning technology", "TU Dresden", "Oct 2012", "Mar 2013", "Completed", "Dr. Hund, TU Dresden"}
            })
            .setMemberships(new String[][]{
                {"ITET", "Institutional", "2008", "Present"},
                {"IEB", "Institutional", "2008", "Present"}
            })
            .setAwards(new String[][]{
                {"International", "Master in Textile and Clothing", "2013", "Germany", "For pursuing the M.Sc. degree"}
            })
            .setPublications(new String[][]{
                {"Conference Proceeding", "Study on the percolation threshold of conductive hybrid yarn; Textile Research Conference 2014, 8-9 August, Bangladesh."},
                {"Conference Proceeding", "Effect of Functional Group of Reactive Dye on Properties of Dyed Cotton Fabric, Textile Research Conference 2015, 26 December, Bangladesh."},
                {"Journal Article", "Application of Purified Curcumin as Natural Dye on Cotton and Polyester, 2014, International Journal of Engineering & Technology IJET-IJENS Vol:14 No:05"},
                {"Journal Article", "Application of electrospinning techniques for the production of tissue engineering scaffolds: A Review. European Scientific Journal, Volume 10, 2014 (15), pp 265-278."},
                {"Journal Article", "Effect of Electrospinning Parameters on Fiber Morphology of Tissue Engineering Scaffolds: A Review, Journal of Fashion Technology & Textile Engineering; 2014."},
                {"Journal Article", "Benefits of Enzymatic process in Textile Wet Processing. International Journal of Fiber and Textile Research, 2015, 5 (2), pp 16-19."},
                {"Journal Article", "Application of Purified Lawsone as Natural Dye on Cotton and Silk Fabric; Journal of Textiles; 2015"},
                {"Journal Article", "Dyeing of cotton and silk fabric with purified natural curcumin dye; International Journal of Scientific Engineering and Technology; 2014, Vol. 3, Issue No. 7, PP 838-844."},
                {"Journal Article", "Novel Approach to Dye Polyethylene Terephthalate (PET) Fabric in Supercritical Carbon Dioxide with Natural Curcuminoid Dyes. Fibres & Textiles in Eastern Europe, 2019."},
                {"Journal Article", "Production of Tissue Engineering Scaffolds from Poly Caprolactone (PCL) and its Microscopic Analysis; International Journal of Textile Science (USA); Volume 3, 2014 (3)"},
                {"Journal Article", "Water criteria evaluation for drinking and irrigation purposes: a case study in one of the largest rivers of Sundarbans World Heritage region. Water Supply, 22(6), 5800-5817, 2022."},
                {"Journal Article", "Investigating the Functional and Comfort properties of a Face Mask Based on a Coolmax® Blended Cotton Fabric. Fibres & Textiles in Eastern Europe, 2022."},
                {"Journal Article", "Ultrasonic-assisted sustainable extraction and dyeing of organic cotton fabric using natural dyes from Dillenia indica leaf. Heliyon, 9(8), 2023."},
                {"Journal Article", "Utilization of post-consumer waste for sustainable denim manufacturing. Case Studies in Chemical and Environmental Engineering, 8, 100415, 2023."},
                {"Journal Article", "Contribution of Groundwater quality to the Industrialization of Textile Sector in Bangladesh. Case Studies in Chemical and Environmental Engineering, 100790, 2024."}
            });

        // --- Mohammad Billal Hossain ---
        prof("billal", "Mohammad Billal Hossain", "Associate Professor",
             "billal@acadexa.edu", "01911406932", "TEX", "Textile Engineering (TE)",
             "AC-212, C-1", "May 03, 2025",
             "Mohammad Billal Hossain is currently working as an Associate Professor in the Department of "
             + "Textile Engineering at the Acadexa (Acadexa), "
             + "University Town, an esteemed institution affiliated with Acadexa University. With over 15 years of "
             + "teaching experience, he is dedicated to nurturing the next generation of textile engineers by "
             + "combining academic rigor with practical industry insights. He began his professional career as "
             + "a Production Officer at Sinha Textile Group, and later served as an Associate Professor at "
             + "Primeasia University, where he also held the role of Co-Chairperson of the Department of Textile "
             + "Engineering. He earned both his B.Sc. and M.Sc. in Textile Engineering from the Bangladesh "
             + "University of Textiles (BUTEX), graduating first in his department during his master's program. "
             + "Currently, he is pursuing a Ph.D. in Textile Engineering as a research fellow at University Town University "
             + "of Engineering & Technology (DUET). An alumnus of Notre Dame College, University Town, his areas of "
             + "interest include textile innovation, sustainable manufacturing, and advanced engineering practices.")
            .setEducation(new String[][]{
                {"M.Sc. in Textile Engineering", "Textile Engineering (Yarn Manufacturing)", "Bangladesh University of Textiles", "Bangladesh", "2017"},
                {"B.Sc.", "Textile Technology", "The College of Textile Technology, Acadexa University", "Bangladesh", "2009"},
                {"Ph.D. in Textile Engineering", "Textile Engineering", "Acadexa University", "Bangladesh", "Pursuing"}
            })
            .setExperience(new String[][]{
                {"Associate Professor", "Acadexa", "Acadexa Avenue, University Town", "May 2025", "Present"},
                {"Associate Professor", "Primeasia University", "Banani", "Jan 2023", "Apr 2025"}
            })
            .setMemberships(new String[][]{
                {"ITET", "Institutional", "2009", "Present"},
                {"IEB", "Institutional", "2009", "Present"}
            });

        // ============ INDUSTRIAL & PRODUCTION ENGINEERING (IPE) ============

        // --- Raihan Ahmed Joy (Head of Department) ---
        prof("joy", "Raihan Ahmed Joy", "Assistant Professor",
             "rajoy@acadexa.edu", "", "IPE", "Industrial & Production Engineering (IPE)",
             "", "March 08, 2020",
             "This is Raihan Ahmed Joy, Assistant Professor of Industrial and Production Engineering at the "
             + "Acadexa (Acadexa) in Bangladesh. His current research "
             + "looks at the Green Economy and the Sustainability of Supply Chain. He has completed his Master of "
             + "Engineering in Industrial and Production Engineering from Bangladesh University of Engineering and "
             + "Technology (BUET) and his B.Sc. in Industrial and Production Engineering from Khulna University of "
             + "Engineering and Technology (KUET). His research interests span many areas such as Computer "
             + "Integrated Manufacturing, Operations Management, Supply Chain Management and Quality Management. "
             + "He has enormous interest in the field of Case Study and Debate related workings as he has huge "
             + "experience in these fields.")
            .setEducation(new String[][]{
                {"Master of Engineering", "Industrial and Production Engineering", "Bangladesh University of Engineering & Technology (BUET)", "Bangladesh", "2022"},
                {"B.Sc.", "Industrial and Production Engineering", "Khulna University of Engineering and Technology (KUET)", "Bangladesh", "2019"}
            })
            .setExperience(new String[][]{
                {"Assistant Professor", "Acadexa", "Acadexa Avenue, University Town", "Mar 2024", "Present"},
                {"Lecturer", "Acadexa", "Acadexa Avenue, University Town", "Mar 2020", "Mar 2024"}
            })
            .setInterests(new String[][]{
                {"Computer Integrated Manufacturing", "Cellular Manufacturing System (CMS) & Group Technology (GT)", "Optimize time and cost. Also improving productivity."},
                {"Operations Management", "Forecasting, Scheduling, Inventory Model Analysis", "Reduce the defects and profit maximization."},
                {"Quality Management", "Control & Improvement", "Improve the quality as much as possible."},
                {"Supply Chain Management", "Planning and Managing Inventory, Transportation Policies and Models", "Green and Sustainable Supply Chain Management creation."}
            })
            .setSupervisions(new String[][]{
                {"BSc", "The Financial Impact of COVID-19 on Small and Medium Enterprises and Path of their Recovery", "Khandaker Rafi Uddin, Sheikh Fahim Shahriar, Minhazul Islam, Marjanul Islam", "Impact analysis of COVID-19 on SME", "Completed"},
                {"BSc", "Improving Quality, Productivity, and Cost Aspects of a Sewing Line of Apparel Industry Using TQM Approach", "Md. Sulaiman Hawlader, Md. Rafayat Hossain, Shariful Islam, Hosen Mahmud", "Total Quality Management (TQM)", "Completed"}
            })
            .setProjects(new String[][]{
                {"PLC Based Pneumatic Product Sorting System", "Development of a PLC Based Pneumatic Product Sorting System", "University", "Jan 2019", "Jan 2019", "Completed", "—"},
                {"Planning Development and Quality Management System (PDQMS)", "Planning Development and Quality Management System (PDQMS)", "Brothers Furniture", "Jan 2018", "Jan 2018", "Completed", "—"},
                {"Vehicle Location Tracking System Development", "Design and implementation of Vehicle Location Tracking System developing Android Application.", "University", "Jan 2018", "Jan 2018", "Completed", "—"}
            })
            .setMemberships(new String[][]{
                {"Member", "Individual", "2019", "Present"},
                {"Member", "Institutional", "2018", "Present"},
                {"Former President", "Institutional", "2018", "2019"}
            })
            .setAwards(new String[][]{
                {"International", "Undergraduate Research Paper Award: Winning the First Place", "2020", "United States", "Feasibility Study of Cellular Manufacturing System in a Wooden Furniture Industry - The 5th North American International Conference on Industrial Engineering and Operations Management"},
                {"National", "Dean's Award in B.Sc.", "2019", "Bangladesh", "Dean's award is given for outstanding academic results."},
                {"National", "Supply Chain Case Contest Winner 2019", "2019", "Bangladesh", "Awarded Supply Chain Case Contest Winner 2019."},
                {"National", "Government Scholarship in HSC", "2014", "Bangladesh", "Ministry of Education, Bangladesh"},
                {"National", "Government Scholarship in SSC", "2012", "Bangladesh", "Ministry of Education, Bangladesh"},
                {"National", "Talent Pool Scholarship", "2010", "Bangladesh", "—"}
            })
            .setPublications(new String[][]{
                {"Conference Proceeding", "Feasibility Study of Cellular Manufacturing System in a Wooden Furniture Industry: A Case Study"},
                {"Journal Article", "Evaluating Backpack Utilizing Anthropometric Measurements to Ensure Ergonomic Fit and Ease for Bangladeshi Students"},
                {"Journal Article", "Analysis of Microstructure, Recrystallization, and Hardness of Copper Metal Based on Cold Working and Annealing Processes"},
                {"Journal Article", "Identifying the Potential Reasons Behind the Price-increasing Issues in Vegetable Supply Chain in Bangladesh and Proposing Possible Solutions"},
                {"Journal Article", "Design and implementation of vehicle location tracking system for University Bus Developing Android Application"},
                {"Journal Article", "Investigation and Design Set up of Style Change over Delay and Implementation of a Lean Tool SMED in Ready-Made Garments Industry: A Cost-Effective Lean Concept with Enhancing Profitability"},
                {"Journal Article", "Improving Quality, Productivity, and Cost Aspects of a Sewing Line of Apparel Industry Using TQM Approach"}
            });

        // --- Md. Saifur Rahman ---
        prof("msrahman", "Md. Saifur Rahman", "Assistant Professor",
             "msrahman@acadexa.edu", "+8801923953391", "IPE", "Industrial & Production Engineering (IPE)",
             "", "December 02, 2018",
             "Md. Saifur Rahman completed his B.Sc. in Industrial and Production Engineering from Khulna "
             + "University of Engineering and Technology in 2014. During his undergraduate program he got "
             + "university technical scholarship. His research interest areas are lean manufacturing, supply "
             + "chain management, operations management, human factors engineering, ceramic materials and "
             + "material science.");

        // --- Sadia Binte Kausar ---
        prof("kausar", "Sadia Binte Kausar", "Assistant Professor",
             "sbkausar@acadexa.edu", "+8801622169405", "IPE", "Industrial & Production Engineering (IPE)",
             "AD-201, C-11", "August 01, 2022",
             "Completed both B.A. and M.A. in English Literature & Cultural Studies from Jahangirnagar "
             + "University. Enthusiastic about making my students grow a passion for learning and think for "
             + "themselves. Towards a relentless journey of self-improvement. Teaching and learning at Acadexa "
             + "since August 2022!");

        // ============ COMPUTER SCIENCE & ENGINEERING (CSE) ============

        // --- Sadia Sazzad (Head of Department) ---
        prof("sazzad", "Sadia Sazzad", "Assistant Professor",
             "ssazzad@acadexa.edu", "01741700037", "CSE", "Computer Science & Engineering (CSE)",
             "AC-211, C-03", "",
             "Sadia Sazzad holds a B.Sc. and M.Sc. degree in Information Technology from Jahangirnagar "
             + "University, University Town. She is an academic and researcher with interests in operating systems, "
             + "computer networks, and applied computing. Her work involves teaching, academic content "
             + "development, and interdisciplinary research in data analysis and machine learning.")
            .setEducation(new String[][]{
                {"M.Sc.", "Information Technology (IT)", "Institute of Information Technology (IIT)", "Bangladesh", "2017"},
                {"B.Sc.", "Information Technology (IT)", "Institute of Information Technology (IIT)", "Bangladesh", "2016"}
            })
            .setExperience(new String[][]{
                {"Asst. Professor (Computer Science and Engineering)", "Acadexa", "University Town", "Mar 2023", "Present"},
                {"Lecturer (Computer Science and Engineering)", "Acadexa", "University Town", "Jan 2019", "Mar 2023"},
                {"Lecturer (Computer Science and Engineering)", "Prime University", "University Town", "Jul 2017", "Jan 2019"}
            })
            .setPublications(new String[][]{
                {"Journal Article", "Proposed idea for monitoring the sign of volcanic eruption by using the optical frequency comb. International Research Journal of Engineering and Technology, vol. 5, no. 4, pp. 2581-2583, April 2018."},
                {"Journal Article", "Investigate FWM effect and optical power management by employing the EDFAs. International Research Journal of Engineering and Technology, vol. 5, no. 5, pp. 1937-1939, May 2018."},
                {"Conference Proceeding", "Identification of users feature based on facebook snippets. 2019 International Conference on Advances in Computing and Communication Engineering (ICACCE), pp. 1-5, IEEE."},
                {"Journal Article", "A Machine Learning Approach to Detect the Brain Stroke Disease. 2022 4th International Conference on Smart Systems and Inventive Technology (ICSSIT), pp. 897-901, IEEE."},
                {"Journal Article", "An extensive sunflower dataset representation for successful identification and classification of sunflower diseases. Data in Brief, 42, 108043, 2022."},
                {"Journal Article", "A comprehensive guava leaves and fruits dataset for guava disease recognition. Data in Brief, 108174, 2022."},
                {"Journal Article", "RoseNet: Rose Leave Dataset for the development of an automation system to recognize the diseases of Rose. Data in Brief, 44, 108497, 2022."}
            });

        // --- Shakila Shafiq ---
        prof("sshafiq", "Shakila Shafiq", "Lecturer",
             "sshafiq@acadexa.edu", "+8801991677002", "CSE", "Computer Science & Engineering (CSE)",
             "AC-207, C-07", "July 2023",
             "Shakila Shafiq received the B.Sc. degree in Information Technology (IT) from Jahangirnagar "
             + "University, University Town, in 2022, securing first position. She completed her M.Sc. degree "
             + "in Information and Communication Technology (ICT) at the same institute in 2024, again achieving "
             + "first position. Currently, she is working as a Lecturer of Computer Science and Engineering (CSE) "
             + "at Acadexa, a a modern digital campus, since July 2023. She has conducted "
             + "her undergraduate research project in the area of nature-inspired algorithms and machine learning, "
             + "published in a high-quality Q1 journal. Her research interests include healthcare, nature-inspired "
             + "algorithms, machine learning, deep learning, neural networks, software-defined networking, and the "
             + "internet of things.")
            .setEducation(new String[][]{
                {"M.Sc.", "Information & Communication Technology (ICT)", "Jahangirnagar University", "Bangladesh", "2024"},
                {"B.Sc.", "Information Technology (IT)", "Jahangirnagar University", "Bangladesh", "2022"}
            })
            .setExperience(new String[][]{
                {"Lecturer", "Acadexa", "Acadexa Avenue, University Town", "Jul 2023", "Present"}
            })
            .setInterests(new String[][]{
                {"Deep Learning", "Building and training neural network models for image and healthcare data analysis.", "Advancing disease diagnosis using deep learning."},
                {"Internet of Things", "Designing connected systems with embedded devices and sensors.", "Smart and automated real-world applications."},
                {"Machine Learning", "Developing algorithms that learn patterns from data for prediction and decision making.", "Practical machine learning solutions."},
                {"Nature-inspired Algorithm", "Optimization techniques inspired by natural processes for complex problem solving.", "Efficient and effective problem solving."},
                {"Neural Networks", "Architectures and training methods of artificial neural networks.", "Research in neural computing."},
                {"Software-defined Networking", "Programmable control and management of network infrastructure.", "Modern, flexible and reliable networks."}
            })
            .setProjects(new String[][]{
                {"Hybrid Nature-inspired algorithm and AI-based techniques for the diagnosis of Neurodegenerative Diseases", "Research Project", "—", "Jul 2021", "Jun 2023", "Completed", "IIT, JU"},
                {"Bio-inspired algorithms for the diagnosis of Neurodegenerative Diseases", "Research Project", "—", "Mar 2021", "Feb 2022", "Completed", "IIT, JU"},
                {"Gachwalee - An e-commerce website for plants selling online", "Research Project", "—", "Mar 2020", "Jul 2020", "Ongoing", "IIT, JU"},
                {"FindMe - An orientation and location tracking System using MPU 6050", "Microcontroller", "—", "Oct 2019", "Feb 2020", "Ongoing", "IIT, JU"},
                {"Dual-Axis Solar Tracker System", "IoT, Microcontroller", "—", "Mar 2018", "Sep 2018", "Completed", "IIT, JU"},
                {"Home Automation - A home appliance control system using IR sensor", "IoT", "—", "Sep 2017", "Feb 2018", "Completed", "IIT, JU"}
            })
            .setAwards(new String[][]{
                {"National", "ICT Ministry Research Fellowship", "2023", "Bangladesh", "To encourage innovation in the Information and Communication sector, the Government of Bangladesh provides funds to individuals or organizations."}
            })
            .setPublications(new String[][]{
                {"Conference Proceeding", "Deep Learning-Enabled Alzheimer's Disease Detection from MRI Image and Its Management. 16th International Conference on Brain Informatics (BI 2023), Hoboken & New York, USA. Springer Nature."},
                {"Journal Article", "Comprehensive Analysis of Nature-Inspired Algorithms for Parkinson's Disease Diagnosis"}
            });

        // --- Utpol Kanti Das ---
        prof("ukdas", "Utpol Kanti Das", "Lecturer",
             "ukdas@acadexa.edu", "+8801859222633", "CSE", "Computer Science & Engineering (CSE)",
             "", "January 01, 2019",
             "Utpol Kanti Das, from Rangamati Sadar, Rangamati, completed his Bachelor of Science and Master "
             + "of Science, both in Computer Science and Engineering disciplines, from Rangamati Science and "
             + "Technology University. Because of his outstanding academic performance in 2019, the university "
             + "awarded him the Personal Academic Improvement Certificates Award-2019. Now Utpol is working as a "
             + "Lecturer in the Department of Computer Science and Engineering at Acadexa since January 1, 2019. "
             + "He started his teaching journey as a Lecturer in the Department of Computer Science and "
             + "Engineering at Port City International University, Chittagong. His research interests include "
             + "computer vision, artificial intelligence, and natural language processing. He has more than 10 "
             + "publications, including journals and conferences. His M.Sc. thesis, titled \"Bengali handwritten "
             + "equation solving system\", was published in the top-ranked Q1 journal \"Journal of King Saud "
             + "University - Computer and Information Sciences\".")
            .setEducation(new String[][]{
                {"M.Sc.", "Computer Science and Engineering", "Rangamati Science and Technology University", "Bangladesh", "2021"},
                {"B.Sc.", "Computer Science and Engineering", "Rangamati Science and Technology University", "Bangladesh", "2018"}
            })
            .setExperience(new String[][]{
                {"Lecturer, Dept. of CSE", "Acadexa", "University Town", "Mar 2024", "Present"},
                {"Lecturer, Dept. of CSE", "Port City International University", "Chattogram", "May 2023", "Mar 2024"}
            })
            .setInterests(new String[][]{
                {"Artificial Intelligence (AI)", "Creating systems capable of performing tasks that typically require human intelligence - machine learning, deep learning, NLP and computer vision enable analysis, learning, prediction and autonomous decision making.", "Enhanced efficiency, innovation, accuracy and real-world impact."},
                {"Computer Vision", "Enabling machines to understand and interpret the visual world - object detection, face recognition, medical image analysis and augmented reality.", "Advance state-of-the-art algorithms and bridge the gap between computer vision and human perception."},
                {"Natural Language Processing (NLP)", "Helping computers understand, interpret and generate human language - translation, sentiment analysis, summarization and question-answer systems.", "Advance NLP algorithms and real-world application integration."}
            })
            .setAwards(new String[][]{
                {"International", "Best Reviewed (Easy Chair) Award", "2022", "Thailand", "Awarded for the paper presented at the International Conference on Intelligent Computing and Optimization 2022."},
                {"National", "Personal Academic Improvement Certificates Award-2019", "2019", "Bangladesh", "For outstanding academic performance."}
            })
            .setPublications(new String[][]{
                {"Journal Article", "Fish Disease Detection System: A Case Study of Freshwater Fishes of Bangladesh"},
                {"Journal Article", "Supervised learning-based cancer detection"},
                {"Journal Article", "Bengali handwritten equation solving system"},
                {"Conference Proceeding", "A Deep Learning Approach for Detecting Bangladeshi Counterfeit Currency"},
                {"Conference Proceeding", "Content Based Email Spam Classifier as a Web Application Using Naive Bayes Classifier"},
                {"Conference Proceeding", "Emotion, Age and Gender Recognition using SURF, BRISK, M-SVM and Modified CNN"},
                {"Conference Proceeding", "Improved Face Detection System"},
                {"Conference Proceeding", "Intelligent Cancer Detection System"},
                {"Conference Proceeding", "Cancer Cell Segmentation Based on Unsupervised Clustering and Deep Learning"},
                {"Conference Proceeding", "Intelligent Face Detection and Recognition System"}
            });

        // ============ ELECTRICAL & ELECTRONIC ENGINEERING (EEE) ============

        // --- Muaz Rahman (Head of Department) ---
        prof("muaz", "Muaz Rahman", "Assistant Professor",
             "muaz@acadexa.edu", "01908189430", "EEE", "Electrical & Electronic Engineering (EEE)",
             "", "January 2020",
             "Muaz Rahman is an Assistant Professor in the Department of Electrical and Electronic "
             + "Engineering at the Acadexa (Acadexa). He completed "
             + "his Bachelor's program in Electrical and Electronic Engineering from Ahsanullah University of "
             + "Science and Technology (AUST), Bangladesh in 2014 and the Master of Engineering Science "
             + "(M.Eng.Sc.) from Curtin University, Australia in 2017. He has been working as an Assistant "
             + "Professor at Acadexa, a a modern digital campus, since January 2020. His "
             + "main research interests are Smart Grid Technologies, Internet of Things (IoT), Machine Learning, "
             + "AI, Hybrid Renewable Energy Systems, Energy Storage Systems, Energy Management Strategies, "
             + "Blockchain, and Data Science.");

        // --- Engr. Shakhawat Parvez ---
        prof("sparvez", "Engr. Shakhawat Parvez", "Lecturer",
             "sparvez@acadexa.edu", "+8801913-730609", "EEE", "Electrical & Electronic Engineering (EEE)",
             "", "January 2019",
             "Assalamu Alaikum, I am Shakhawat Parvez, serving as a Lecturer in this esteemed department since "
             + "January 2019. Prior to this, I held a full-time lecturer position in the Department of Electrical "
             + "and Electronic Engineering at a private university for over three years. I attained my B.Sc. "
             + "engineering degree in Electrical and Electronic Engineering (EEE) in 2014 from Khulna University "
             + "of Engineering & Technology (KUET), where I achieved Summa Cum Laude distinction (position 4th "
             + "out of 120 students), ranking in the top 3% of my class. My research journey in computational "
             + "nanoelectronics began with my pursuit of the M.Sc. Engineering degree in EEE since 2020. My core "
             + "research interest lies in discovering nonconventional novel materials through the use of "
             + "computational quantum chemistry, aimed at enhancing carrier generation in photovoltaics.");

        // --- Md. Tuhin Zahan ---
        prof("tzahan", "Md. Tuhin Zahan", "Lecturer",
             "mtzahan@acadexa.edu", "01783202208", "EEE", "Electrical & Electronic Engineering (EEE)",
             "", "",
             "Md. Tuhin Zahan has given service as a Lecturer in the department of EEE at the National "
             + "Institute of Textile Engineering and Research (Acadexa). He completed his bachelor program at "
             + "Bangladesh Army University of Engineering & Technology with a major in Power, and pursued his "
             + "M.Sc. program at Khulna University of Engineering & Technology with a specialization in "
             + "Communication Systems. His interested fields of research are communication systems, power "
             + "systems, and electronics.");

        // ============ FASHION DESIGN & APPAREL ENGINEERING (FDAE) ============

        // --- Dr. Md. Abul Kalam (Head of Department) ---
        prof("akalam", "Dr. Md. Abul Kalam", "Assistant Professor",
             "akalam@acadexa.edu", "+8801942855065", "FDAE", "Fashion Design & Apparel Engineering (FDAE)",
             "AC-211, C-04", "January 01, 2019",
             "Dr. Md. Abul Kalam has been working in the Department of Physics at National Institute of "
             + "Textile Engineering and Research (Acadexa), a a modern digital campus, "
             + "since 1 January 2019, serving as an Assistant Professor since 1 September 2019. His research "
             + "interests include nanomaterials especially carbon nanotubes (CNTs) synthesis using plasma "
             + "technology, cellulose nanofiber, nanocomposite, nanobiocomposite, polymer composite production "
             + "and their characterization, and experimental and theoretical study of transport phenomena. He "
             + "obtained his Ph.D. in 2018 from Shizuoka University, Japan on Optoelectronics and Nanostructure "
             + "Sciences, and completed his B.Sc. and M.Sc. in Physics from the Acadexa University. His Ph.D. "
             + "dissertation was titled \"Study of the bipolar pulsed arc discharge method for the efficient "
             + "production of single wall carbon nanotubes\".");

        // --- Md. Washim Akram ---
        prof("washim", "Md. Washim Akram", "Assistant Professor",
             "wakram@acadexa.edu", "01759790001", "FDAE", "Fashion Design & Apparel Engineering (FDAE)",
             "", "",
             "Md. Washim Akram has been working as an Assistant Professor at the National Institute of "
             + "Textile Engineering and Research (Acadexa). Prior to that, he served as a merchandiser for the "
             + "prominent Bangladeshi clothing company Al-Muslim Group from 2014 to 2018. He developed the skills "
             + "necessary to seamlessly connect the business and education sectors. He earned a B.Sc. in Textile "
             + "Engineering from Acadexa University of Engineering & Technology and an M.Sc. in Textile "
             + "Engineering from the Acadexa University. His master's thesis was \"Fabrication and "
             + "Characterization of Antimicrobial Wound Dressing Nanofibrous Materials using PVA-Betel Leaf "
             + "Extract\", and he has high research interest in Nanotechnology, Bio-Composite Materials & "             + "Polymers, and Recycled Waste Materials.");
    }
}
