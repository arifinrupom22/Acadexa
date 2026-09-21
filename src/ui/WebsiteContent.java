/*
 * Acadexa – Smart University Management System (ACADEXA)
 * WebsiteContent.java - Public website content for the five academic
 * departments and their faculty / staff / lab / research information.
 *
 * This class is a static content provider. It builds five DepartmentDetail
 * objects (CSE, EEE, TEX, IPE, FDAE) that power the department pages.
 * Detailed teacher profiles live in WebsiteProfiles and are reused here.
 *
 * OOP Concepts:
 * - ArrayList Collections: Faculty / staff lists stored in ArrayLists
 * - Encapsulation: Data is hidden inside model objects, accessed via getters
 * - Object Reference: DepartmentDetail holds a TeacherProfile as its head
 */

package ui;

import model.DepartmentDetail;
import model.TeacherProfile;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

public final class WebsiteContent {

    private static final Map<String, DepartmentDetail> DEPARTMENTS = new LinkedHashMap<>();

    // Every profile ever created (detailed ones from WebsiteProfiles plus the
    // basic member profiles created here) so the View Profile buttons can
    // always open a page for any faculty / staff member.
    private static final Map<String, TeacherProfile> ALL_PROFILES = new LinkedHashMap<>();

    private WebsiteContent() {
    }

    static {
        buildDepartments();
    }

    /** Returns a department by its key (CSE, EEE, TEX, IPE, FDAE). */
    public static DepartmentDetail department(String key) {
        return DEPARTMENTS.get(key);
    }

    /** Returns all departments in order. */
    public static Collection<DepartmentDetail> allDepartments() {
        return DEPARTMENTS.values();
    }

    /**
     * Finds any profile by id - detailed (WebsiteProfiles) or basic member.
     */
    public static TeacherProfile findProfile(String id) {
        TeacherProfile p = WebsiteProfiles.get(id);
        if (p == null) {
            p = ALL_PROFILES.get(id);
        }
        return p;
    }

    /**
     * Creates (or reuses) a TeacherProfile for a department member.
     * Detailed profiles from WebsiteProfiles are reused by id; basic member
     * profiles are created once, cached, and shared.
     */
    private static TeacherProfile member(DepartmentDetail d, String id, String name,
                                         String designation, String email, String phone) {
        TeacherProfile p = WebsiteProfiles.get(id);
        if (p == null) {
            p = ALL_PROFILES.get(id);
            if (p == null) {
                p = new TeacherProfile(id, name, designation, email, d.getName());
                p.setDepartmentKey(d.getKey());
                p.setPhone(phone);
                ALL_PROFILES.put(id, p);
            }
        }
        return p;
    }

    private static void buildDepartments() {
        buildCSE();
        buildEEE();
        buildTEX();
        buildIPE();
        buildFDAE();
    }

    // ====================================================================
    // COMPUTER SCIENCE & ENGINEERING
    // ====================================================================

    private static void buildCSE() {
        DepartmentDetail d = new DepartmentDetail();
        d.setKey("CSE");
        d.setName("Computer Science & Engineering (CSE)");
        d.setShortName("CSE");
        d.setTagline("Explore the department overview, leadership, faculty, academic staff, research, laboratories and recent activities.");
        d.setOverview("The Department of Computer Science and Engineering (CSE) at the National Institute of "
                + "Textile Engineering and Research (Acadexa) offers a comprehensive undergraduate program designed "
                + "to equip students with a strong theoretical foundation and practical skills in modern computing "
                + "disciplines. The curriculum covers key areas including programming, data structures, algorithms, "
                + "databases, computer networks, software engineering, artificial intelligence, machine learning, "
                + "data science, and cybersecurity. The department is supported by experienced faculty members and "
                + "well-equipped laboratories, following an outcome-based education framework. Through academic "
                + "rigor, hands-on projects, and co-curricular activities, the CSE department fosters innovation, "
                + "analytical thinking, and problem-solving abilities, preparing graduates for successful careers, "
                + "higher studies, and contributions to national and global technological advancement.");
        d.setHeadMessage("Welcome to the Department of Computer Science and Engineering at Acadexa. Our department is "
                + "committed to providing quality education that develops competent, ethical, and forward-thinking "
                + "computing professionals. We strive to create an academic environment that balances strong "
                + "theoretical knowledge with practical experience to address real-world challenges. Students are "
                + "encouraged to actively participate in research, projects, and collaborative learning activities "
                + "that enhance creativity and professional growth. With the dedication of our faculty and "
                + "continuous academic improvement, we aim to prepare graduates who can contribute effectively to "
                + "society and the rapidly evolving field of computer science.");
        d.setHead(WebsiteProfiles.get("sazzad"));

        // Faculty members (13)
        d.getFaculty().add(member(d, "cse-f1", "Umme Sara", "Assistant Professor", "usara@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f2", "Khondaker Fahad Mia", "Assistant Professor · Mathematics", "kfmia@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f3", "Dr. Sanjoy Kumar Biswas", "Assistant Professor · Mathematics", "dskbiswas@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f4", "Dipanjali Kundu", "Lecturer", "dkundu@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f5", "Jarin Tasnim Tamanna", "Lecturer", "jtasim@acadexa.edu", ""));
        d.getFaculty().add(member(d, "sshafiq", "Shakila Shafiq", "Lecturer", "sshafiq@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ukdas", "Utpol Kanti Das", "Lecturer", "ukdas@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f8", "Tanvir Ahmed", "Lecturer", "tanvir@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f9", "Afsana Akter Sheefa", "Lecturer · Mathematics", "asheefa@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f10", "Shemanta Kumar Biswas", "Lecturer · Mathematics", "shemanta@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f11", "Md. Abul Basar", "Lecturer", "basar.cse@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f12", "Tanmoy Kumar Ghosh", "Lecturer · Physics", "tghosh@acadexa.edu", ""));
        d.getFaculty().add(member(d, "cse-f13", "MD. ALAM MIAH", "Lecturer · CSE", "alam@acadexa.edu", ""));

        // Faculty on study leave (4)
        d.getStudyLeave().add(member(d, "cse-sl1", "Mohammad Sayduzzaman", "Assistant Professor · (Study Leave)", "msayduzzaman@acadexa.edu", ""));
        d.getStudyLeave().add(member(d, "cse-sl2", "Anichur Rahman", "Assistant Professor · (Study Leave)", "arahman@acadexa.edu", ""));
        d.getStudyLeave().add(member(d, "cse-sl3", "Kamrul Hasan", "Lecturer · (Study Leave)", "khasan@acadexa.edu", ""));
        d.getStudyLeave().add(member(d, "cse-sl4", "Tashmir Reza Tamanna", "Lecturer · (Study Leave)", "trtamanna@acadexa.edu", ""));

        // Academic staff (6)
        d.getStaff().add(member(d, "cse-s1", "Md Sheblu Rahman", "Technical Officer", "srahman@acadexa.edu", "01724018151"));
        d.getStaff().add(member(d, "cse-s2", "MD ABDUR Rob", "Technical Officer · Physics", "marob@acadexa.edu", "01761322282"));
        d.getStaff().add(member(d, "cse-s3", "Md. Redwanul Tanvir Adnan", "Technical Officer", "rtadnan@acadexa.edu", "01711427837"));
        d.getStaff().add(member(d, "cse-s4", "Rimon", "Lab Attendant", "", "01743873309"));
        d.getStaff().add(member(d, "cse-s5", "Ziaul Hoque", "Lab Attendant", "ziaul@acadexa.edu", "01766030186"));
        d.getStaff().add(member(d, "cse-s6", "MD. Hadiuzzaman", "Lab Attendant", "hadiuzzamanm143@gmail.com", "01721115145"));

        d.setPublications(new String[][]{
            {"Machine Learning-based Intrusion Detection System through WPA3 Protocol in Smart Contract System",
             "Sayduzzaman, M., Tamanna, J. T., Sazzad, S., Rahman, M., & Rahman, T.", "2024"},
            {"Investigation of the Shape Mechanism of Green Synthesized Silver Nanoparticles on Cotton Fabrics",
             "Toufique Ahmed, R. Tugrul Ogulata, Md. Abul Kalam", "2024"},
            {"A Blockchain-Based Framework for COVID-19 Detection Using Stacking Ensemble of Pre-Trained Models",
             "Kushal, K. S., Ahmed, T., Uddin, M. A., & Uddin, M. N.", "2023"}
        });

        d.setLabs(new String[][]{
            {"Advance Computing Lab",
             "We built this programming lab with insightful insight into the development of knowledge and "
             + "expertise on the technological web. Basic software, compilers and editors for programming have "
             + "been introduced to this laboratory workspace. The journey of learning and experience starts here "
             + "and enriches each student with a wide range of technical skills."},
            {"Communication & Computer Networks Lab",
             "This laboratory is equipped with networking racks, routers, switches, and simulation software for "
             + "hands-on study of computer networks. Students configure LAN topologies, IP addressing, routing "
             + "protocols and network security basics. Packet-level analysis and practical troubleshooting "
             + "develop strong networking skills. The lab supports courses in data communication, computer "
             + "networks and network security."},
            {"Computer Lab 1",
             "Computer Lab 1 is a modern teaching laboratory with high-performance desktop workstations. It "
             + "hosts programming, data structures and software engineering classes with compilers and IDEs for "
             + "multiple languages. The lab is also used for coding contests, practice sessions and group "
             + "project work. Every workstation is connected to the campus network for collaborative learning."},
            {"Computer Lab 2",
             "Computer Lab 2 provides additional capacity for larger batches and advanced computing courses. It "
             + "is equipped with the latest systems, projection facilities and collaboration tools. Courses such "
             + "as database management systems, operating systems and web technologies are taught here. The lab "
             + "also supports research work in machine learning and data science."},
            {"Computer Programming Lab",
             "The Computer Programming Lab is the foundation lab for first-year computing students. Students "
             + "practice algorithm design, flowcharting and structured programming in C, Java and Python. Weekly "
             + "guided sessions turn programming theory into hands-on confidence. Tutors provide one-on-one "
             + "assistance during lab hours."},
            {"Physics Lab",
             "The Physics Laboratory supports the compulsory physics courses with experiments in mechanics, "
             + "optics, electricity and modern physics. Students use vernier callipers, optical benches, "
             + "oscilloscopes and digital multimeters to verify physical laws. Careful measurement, error "
             + "analysis and report writing are emphasized. The lab builds the experimental foundation needed "
             + "for engineering courses."}
        });

        DEPARTMENTS.put("CSE", d);
    }

    // ====================================================================
    // ELECTRICAL & ELECTRONIC ENGINEERING
    // ====================================================================

    private static void buildEEE() {
        DepartmentDetail d = new DepartmentDetail();
        d.setKey("EEE");
        d.setName("Electrical & Electronic Engineering (EEE)");
        d.setShortName("EEE");
        d.setTagline("Explore the department overview, leadership, faculty, academic staff, research, laboratories and recent activities.");
        d.setOverview("Electrical and Electronic Engineering (EEE) at Acadexa is a future-centric department devoted "
                + "to cultivating competent engineers for the fast-evolving domains of power, electronics, "
                + "communication, and intelligent automation. Established in August 2019, the department has "
                + "been progressively enriching its academic ecosystem to align with Bangladesh's industrial "
                + "momentum and technology-driven transformation. Our academic philosophy blends rigorous "
                + "fundamentals with practical mastery. From circuit analysis, measurement and instrumentation, "
                + "and digital systems to electrical machines, power electronics, control engineering, and "
                + "communication fundamentals, students are trained to think analytically, design responsibly, "
                + "and solve real-world problems with precision. To strengthen experiential learning, the "
                + "department provides modern lab facilities, including the Electrical Circuits, Electronics, "
                + "and VLSI Lab, Power System & Communication Engineering Lab, and Electrical Machine & Power "
                + "Electronics Lab, enabling students to transform theory into hands-on competence. Beyond "
                + "classrooms, we promote teamwork, research curiosity, professional ethics, and industry-"
                + "relevant skill development through projects, seminars, and continuous practice.");
        d.setHeadMessage("As the Head of the Department of Electrical and Electronic Engineering (EEE), I extend my "
                + "heartfelt welcome to you at Acadexa. Our department is committed to nurturing intellectually "
                + "agile, ethically grounded, and industry-ready engineers through quality teaching, disciplined "
                + "academic practice, and research-oriented learning. With state-of-the-art laboratory facilities "
                + "and a supportive academic culture, we empower students to explore, experiment, and innovate "
                + "with confidence. EEE offers a remarkably broad horizon of career opportunities - our graduates "
                + "are prepared for the power and energy sector as well as the communication and electronics "
                + "domains. Most importantly, cultivate discipline, professionalism, and lifelong learning from "
                + "day one; be curious, resilient, and proactive, and pursue excellence throughout your journey "
                + "at Acadexa.");
        d.setHead(WebsiteProfiles.get("muaz"));

        // Faculty members (9)
        d.getFaculty().add(member(d, "eee-f1", "Dr. Mohammed Shahriar Sabuktagin", "Professor", "mssabuktagin@acadexa.edu", ""));
        d.getFaculty().add(member(d, "sparvez", "Engr. Shakhawat Parvez", "Lecturer", "sparvez@acadexa.edu", ""));
        d.getFaculty().add(member(d, "eee-f3", "Lilufar Yeasmin", "Lecturer", "lyeasmin@acadexa.edu", ""));
        d.getFaculty().add(member(d, "eee-f4", "Tajmin Khanam", "Lecturer", "tkhanam@acadexa.edu", ""));
        d.getFaculty().add(member(d, "eee-f5", "Md. Musfikur Rahman", "Lecturer", "musfikur@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tzahan", "Md. Tuhin Zahan", "Lecturer", "mtzahan@acadexa.edu", ""));
        d.getFaculty().add(member(d, "eee-f7", "Md. Ibrahim Ahmed", "Lecturer", "miahmed@acadexa.edu", ""));
        d.getFaculty().add(member(d, "eee-f8", "Ihtesham Ibn Malek", "Lecturer", "ihtesham@acadexa.edu", ""));
        d.getFaculty().add(member(d, "eee-f9", "Mst. Farzina Akter", "Lecturer", "farzina@acadexa.edu", ""));

        // Faculty on study leave (2)
        d.getStudyLeave().add(member(d, "eee-sl1", "Md. Ashiqur Rahman", "Assistant Professor · (Study Leave)", "ashiqur@acadexa.edu", ""));
        d.getStudyLeave().add(member(d, "eee-sl2", "Md. Nazrul Islam", "Lecturer · (Study Leave)", "mnislam@acadexa.edu", ""));

        // Academic staff (4)
        d.getStaff().add(member(d, "eee-s1", "Md. Hafijul Islam", "Senior Technical Officer", "mhislam@acadexa.edu", "01671-550552"));
        d.getStaff().add(member(d, "eee-s2", "Mohammad Mehedi Hasan", "Technical Officer", "mmhasan@acadexa.edu", "01671094859"));
        d.getStaff().add(member(d, "eee-s3", "Md. Juwel Rana", "Lab Attendant", "juwelrana960@gmail.com", "01715301170"));
        d.getStaff().add(member(d, "eee-s4", "Md. Shafi Alam", "Lab Attendant", "mdshafialam420@gmail.com", "01798102874"));

        d.setPublications(new String[][]{
            {"Ozone based advanced oxidation technologies for the treatment of tannery effluent",
             "Islam, M. D., Haider, J. B., Mahmud, M., & Hasan, M. M.", "2024"},
            {"Electrochemical oxidation-based process for tannery effluent treatment",
             "Haider, J. B., Hasan, M. M., & Islam, M. D.", "2024"},
            {"Polymer-based nanocomposite application in tannery wastewater treatments",
             "Hasan, M. M., Islam, M. D., Haider, J. B., & Mahmud, M.", "2024"}
        });

        d.setLabs(new String[][]{
            {"Chemistry Lab",
             "Chemistry encompasses the synthesis and study of molecules and materials, the exploration of "
             + "their properties and the development of ways to use them in real life. This involves an "
             + "understanding of the mechanisms of reactions and processes that occur at the molecular level. "
             + "An understanding of the principles of chemistry underlines disciplines such as biochemistry, "
             + "engineering, food science, materials science, nanotechnology and pharmacy."},
            {"Electrical Circuits, Electronics, and VLSI Lab",
             "This laboratory supports courses in basic electrical circuits, analog and digital electronics, "
             + "and VLSI design. Students assemble and test circuits on breadboards and printed boards using "
             + "oscilloscopes and function generators. Simulation tools like Multisim and LTspice complement "
             + "hands-on experiments. Advanced sessions introduce chip-level design using VLSI software tools."},
            {"Electrical Machine and Power Electronics Lab",
             "This lab houses DC machines, induction motors, synchronous machines, transformers and power "
             + "electronic converters. Students perform load tests, speed control experiments and efficiency "
             + "measurements. Power electronics experiments cover rectifiers, inverters and choppers with "
             + "controlled switching. The lab prepares students for careers in the power and energy sectors."},
            {"Power System and Communication Lab",
             "The Power System and Communication Laboratory models generation, transmission and distribution "
             + "systems. Students study load flow, fault analysis and protection schemes using simulation and "
             + "scaled hardware. Communication experiments cover analog and digital modulation, signal analysis "
             + "and transmission lines. Modern measurement instruments are used throughout the laboratory work."}
        });

        DEPARTMENTS.put("EEE", d);
    }

    // ====================================================================
    // TEXTILE ENGINEERING
    // ====================================================================

    private static void buildTEX() {
        DepartmentDetail d = new DepartmentDetail();
        d.setKey("TEX");
        d.setName("Textile Engineering (TE)");
        d.setShortName("TE");
        d.setTagline("Explore the department overview, leadership, faculty, academic staff, research, laboratories and recent activities.");
        d.setOverview("The Department of Textile Engineering (TE) at National Institute of Textile Engineering and "
                + "Research (Acadexa) is committed to excellence in education, research, and innovation to meet the "
                + "evolving needs of the global textile and apparel industry. The department provides a strong "
                + "foundation in textile science, engineering principles, and industrial applications, combining "
                + "theoretical knowledge with practical exposure through modern laboratories, an industry-oriented "
                + "curriculum, and experienced faculty members. Emphasis is placed on sustainable practices, "
                + "advanced textile technologies, and industry-academia collaboration to develop skilled, ethical, "
                + "and industry-ready graduates. From the 2010-2011 academic session, Acadexa began offering the "
                + "Bachelor of Science in Textile Engineering program under the affiliation of the University of "
                + "University Town. The department currently offers B.Sc. in Textile Engineering (major subjects: Yarn "
                + "Manufacturing, Fabric Manufacturing, Wet Processing, and Apparel Manufacturing), M.Sc. in "
                + "Textile Engineering, and MBA in Textile and Apparel Value Chain.");
        d.setHeadMessage("It is my great pleasure to welcome you to the Department of Textile Engineering at Acadexa. The "
                + "department plays a vital role in producing skilled textile professionals by maintaining a strong "
                + "balance between academic excellence, practical training, and industry relevance. The textile and "
                + "apparel sector is a key driver of national economic growth, and our department is committed to "
                + "addressing the challenges and opportunities of this rapidly evolving industry. We continuously "
                + "update our curriculum in line with global technological advancements, sustainability "
                + "requirements, and market demands. Modern laboratory facilities, research-oriented teaching, and "
                + "close collaboration with industry partners ensure that our students gain hands-on experience and "
                + "exposure to real-world industrial practices. Through collective efforts in education, research, "
                + "and collaboration, we aim to contribute meaningfully to sustainable development and "
                + "technological progress in the textile and apparel sector.");
        d.setHead(WebsiteProfiles.get("banna"));

        // Faculty members (16)
        d.getFaculty().add(member(d, "mhasan", "Md. Mahabub Hasan", "Associate Professor", "mhasan@acadexa.edu", ""));
        d.getFaculty().add(member(d, "billal", "Mohammad Billal Hossain", "Associate Professor", "billal@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f3", "Solayman Miah", "Assistant Professor", "smiah@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f4", "Sayed Hasan Mahmud", "Assistant Professor", "shmahmud@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f5", "Mohammad Fateh Ali Khan Panni", "Assistant Professor", "fkpanni@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f6", "Emdadul Haq", "Assistant Professor", "emdadul@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f7", "Nusrat Jahan Ruma", "Lecturer", "njruma@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f8", "Mowshumi Roy", "Lecturer", "mroy@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f9", "Nandita Saha", "Lecturer", "nsaha@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f10", "Md. Fuad Ahmed", "Lecturer", "mfahmed@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f11", "Tanzeena Refat Tumpa", "Lecturer", "trtumpa@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f12", "Prosenjit Sen", "Lecturer", "psen@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f13", "Satu Saha", "Lecturer", "ssaha@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f14", "Md. Mubin Atik Soscho", "Lecturer", "mubin@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f15", "Md. Abidur Rahman Nibir", "Lecturer", "abidur@acadexa.edu", ""));
        d.getFaculty().add(member(d, "tex-f16", "Md. Yasin", "Lecturer", "yasin@acadexa.edu", ""));

        // Faculty on study leave (3)
        d.getStudyLeave().add(member(d, "tex-sl1", "Engr. Nurunnabi", "Assistant Professor · (Study Leave)", "duetnurunnabi@acadexa.edu", ""));
        d.getStudyLeave().add(member(d, "tex-sl2", "Md. Ikramul Islam", "Assistant Professor · (Study Leave)", "mislam@acadexa.edu", ""));
        d.getStudyLeave().add(member(d, "tex-sl3", "Tonmoy Saha", "Lecturer · (Study Leave)", "tonmoy.saha@aalto.fi", ""));

        // Academic staff (12)
        d.getStaff().add(member(d, "tex-s1", "Md. Monowar Hossain Rasel", "Senior Technical Officer", "", "01913-449674"));
        d.getStaff().add(member(d, "tex-s2", "Muhammad Tanjil", "Senior Technical Officer", "mtanjil@acadexa.edu", "01917624404"));
        d.getStaff().add(member(d, "tex-s3", "K.M. Sabbir Saidi", "Senior Technical Officer", "kmsaidi@acadexa.edu", "01715786185"));
        d.getStaff().add(member(d, "tex-s4", "Bivuti Vusan Mondal", "Senior Technical Officer", "bvmondal@acadexa.edu", "+8801721190992"));
        d.getStaff().add(member(d, "tex-s5", "Md. Asaduzzaman Sharkar", "Senior Technical Officer", "masharkar@acadexa.edu", "01738106549"));
        d.getStaff().add(member(d, "tex-s6", "Abdullah Al Noman", "Technical Officer", "anoman@acadexa.edu", "01521232106"));
        d.getStaff().add(member(d, "tex-s7", "Muhammad Ariful Islam", "Sewing Master / Sample Maker", "arifulislam0172217@gmail.com", "01928193719"));
        d.getStaff().add(member(d, "tex-s8", "Hasan Mahmud Sarkar", "Lab Technician", "hasanms@acadexa.edu", "01637681500"));
        d.getStaff().add(member(d, "tex-s9", "Rakib Hossain", "Lab Attendant", "rakibmn55@gmail.com", "01726697210"));
        d.getStaff().add(member(d, "tex-s10", "Md. Sohel Rana Mollah", "Lab Attendant", "dark.sohel007@gmail.com", "01762507157"));
        d.getStaff().add(member(d, "tex-s11", "Suzan Islam", "Office Attendant", "suzanislam0175@gmail.com", "01751279470"));
        d.getStaff().add(member(d, "tex-s12", "Md. Abdul Halim", "Office Attendant", "halim@acadexa.edu", "01912747007"));

        d.setPublications(new String[][]{
            {"Preparation and characterization of handsheet using cellulose based Agri-weed: A sustainable utilization of Urena Lobata fiber",
             "Sadikur Rahman, Kamrul Hasan, Md. Reazuddin Repon, Md. Mahbubul Haque", "2024"},
            {"Contribution of Groundwater quality to the Industrialization of Textile Sector in Bangladesh",
             "Md. Mahabub Hasan, Makoto Takafuji, Md. Shahruzzaman", "2024"},
            {"Agro-Waste from Gladiolus hybrida Plants: Effects of Alkaline Processing on a New Natural Cellulosic Fiber Derived for Polymer Composites",
             "Shibly, Mohammad Abul Hasan", "2024"}
        });

        d.setLabs(new String[][]{
            {"Apparel Manufacturing Lab",
             "Technology is changing swiftly. Once we used manual processes in Apparel Manufacturing which now "
             + "have been replaced with modern technologies. New generation now uses customized software for "
             + "Fashion Design, Virtual Modeling, Garments CAD for Pattern and Marker Development and Robotic "
             + "Spreader and Cutter."},
            {"Fabric Manufacturing Lab",
             "The Fabric Manufacturing Laboratory demonstrates both weaving and knitting technologies. Students "
             + "prepare yarns, set up looms and produce sample woven and knitted fabrics. Machine settings, "
             + "fabric structures and quality parameters are studied systematically. The lab supports courses in "
             + "weaving, knitting and fabric manufacturing technology."},
            {"Quality Control Lab",
             "This laboratory is equipped with testing instruments for fiber, yarn and fabric quality "
             + "evaluation. Students test yarn count, twist, strength, moisture content and fabric properties. "
             + "Tests follow international standards such as ASTM and ISO. Statistical analysis of test data "
             + "helps students interpret and report quality levels."},
            {"Wet Processing Lab",
             "The Wet Processing Laboratory covers pretreatment, dyeing, printing and finishing operations. "
             + "Students perform scouring, bleaching, dyeing and printing experiments on sample fabrics. Dye "
             + "recipes, shade matching and fastness testing are practiced hands-on. The lab emphasizes "
             + "sustainable and eco-friendly processing techniques."},
            {"Yarn Manufacturing Lab",
             "This lab showcases the complete yarn manufacturing sequence from fiber to finished yarn. Students "
             + "operate carding, drawing, roving and spinning machines at laboratory scale. Process parameters "
             + "and their effects on yarn quality are studied experimentally. The lab supports spinning "
             + "technology courses and research projects."}
        });

        DEPARTMENTS.put("TEX", d);
    }

    // ====================================================================
    // INDUSTRIAL & PRODUCTION ENGINEERING
    // ====================================================================

    private static void buildIPE() {
        DepartmentDetail d = new DepartmentDetail();
        d.setKey("IPE");
        d.setName("Industrial & Production Engineering (IPE)");
        d.setShortName("IPE");
        d.setTagline("Explore the department overview, leadership, faculty, academic staff, research, laboratories and recent activities.");
        d.setOverview("Department of Industrial and Production Engineering (IPE) aims to produce competent engineers "
                + "capable of designing, developing, and managing efficient industrial and production systems. The "
                + "program integrates core engineering knowledge with modern industrial practices, including "
                + "manufacturing processes, production systems, operations management, operations research, quality "
                + "control management, project management, supply chain management, industrial automation, and the "
                + "application of emerging technologies aligned with Industry 4.0 and 5.0. The department is "
                + "supported by qualified faculty members, technical officers, and adequate laboratory facilities "
                + "to ensure quality education and practical performance. Emphasis is placed on the development of "
                + "analytical skills, a problem-solving approach, research, and industry-oriented learning through "
                + "thesis work, projects, and internships. Graduates of the department are well prepared for "
                + "professional careers in manufacturing and service industries, as well as for higher studies and "
                + "research, contributing to productivity, efficiency, and sustainable industrial growth in "
                + "Bangladesh.");
        d.setHeadMessage("Welcome to the Department of Industrial and Production Engineering (IPE), a leading department. "
                + "The department is committed to providing quality education and fostering an environment of "
                + "academic excellence, innovation, and professional integrity. Our goal is to develop competent "
                + "engineers equipped with strong analytical skills, practical knowledge, and ethical values to "
                + "meet the challenges of modern industry. The IPE program gives students strong project management "
                + "and problem-solving abilities in addition to a significant, integrated understanding of "
                + "engineering and management. We are proud to have prepared our students for a wide range of "
                + "rewarding employment options as well as higher studies. The department regularly organizes "
                + "seminars, conferences, industrial visits, study tours, industrial internships, and annual events "
                + "to strengthen the student body. We are always excited to work closely with our faculty members, "
                + "students, alumni, and staff, as well as the industries, to achieve our vision and mission.");
        d.setHead(WebsiteProfiles.get("joy"));

        // Faculty members (17)
        d.getFaculty().add(member(d, "ipe-f1", "Kamrun Nahar", "Assistant Professor", "knahar@acadexa.edu", ""));
        d.getFaculty().add(member(d, "msrahman", "Md. Saifur Rahman", "Assistant Professor", "msrahman@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f3", "Mst. Rahima Akter", "Assistant Professor", "mrakter@acadexa.edu", ""));
        d.getFaculty().add(member(d, "kausar", "Sadia Binte Kausar", "Assistant Professor", "sbkausar@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f5", "Md. Mahraj Uddin", "Lecturer", "muddin@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f6", "Mahbuba Zannat", "Lecturer", "mzannat@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f7", "Md. Hasan Ali", "Lecturer", "hasankuet15@gmail.com", ""));
        d.getFaculty().add(member(d, "ipe-f8", "Lailatul Nehar", "Lecturer", "lnehar@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f9", "Sharmin Sultana", "Lecturer", "ssultana@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f10", "Md. Hasin Arman", "Lecturer", "mharman@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f11", "Marzan Hasan Nayeem", "Lecturer", "mhnayeem@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f12", "Proma Acharjee", "Lecturer", "pacharjee@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f13", "Md. Nur Alam Nahid", "Lecturer", "nalam@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f14", "Abdullah Al Fuad", "Lecturer", "abdullah@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f15", "Shakib Al Sharif", "Lecturer", "shakib@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f16", "Md Tahjid Islam Samun", "Lecturer", "tahjid@acadexa.edu", ""));
        d.getFaculty().add(member(d, "ipe-f17", "Ms. Resma Jerin Tumu", "Lecturer", "resmajerin@acadexa.edu", ""));

        // Faculty on study leave (3)
        d.getStudyLeave().add(member(d, "ipe-sl1", "Nurul Ahad Choudhury", "Lecturer · (Study Leave)", "nachoudhury@acadexa.edu", ""));
        d.getStudyLeave().add(member(d, "ipe-sl2", "Oyshik Bhowmik", "Lecturer · (Study Leave)", "obhowmik@acadexa.edu", ""));
        d.getStudyLeave().add(member(d, "ipe-sl3", "Biswas Asha Rahman", "Lecturer · (Study Leave)", "barahman@acadexa.edu", ""));

        // Academic staff (4)
        d.getStaff().add(member(d, "ipe-s1", "Md. Manaziur Rahman", "Senior Technical Officer", "mmrahman@acadexa.edu", "01961978934"));
        d.getStaff().add(member(d, "ipe-s2", "Nur Un Naher", "Technical Officer", "nnaher@acadexa.edu", "01759412907"));
        d.getStaff().add(member(d, "ipe-s3", "MD ALAMGIR HOSSIN", "Lab Technician", "mdalamgirhossin814@gmail.com", "01511143292"));
        d.getStaff().add(member(d, "ipe-s4", "MD. Salauddin Islam", "Lab Attendant", "salauddin@acadexa.edu", "01686289442"));

        d.setPublications(new String[][]{
            {"Supply chain network design: an MILP and Monte Carlo simulation approach",
             "Bhowmik, O., & Parvez, S.", "2024"},
            {"Investigation of the effect of different mordant substances and nonionic surfactant on cotton fabrics dyed with eucalyptus leaf extract by using IR dyeing machine",
             "Sezgin Bozok, S., Ahmed, T., Bebekli, M., & Oğulata, R. T.", "2023"},
            {"Improving Quality, Productivity, and Cost Aspects of a Sewing Line of Apparel Industry Using TQM Approach",
             "Joy, R. A., Hawlader, M. S., Rahman, M. S., Hossain, M. R., Shamim, S. I., & Mahmud, H.", "2024"}
        });

        d.setLabs(new String[][]{
            {"Automation Lab",
             "IPE automation lab is designed to introduce students to the automation and numerical control facets "
             + "of engineering science. In modern science and technology, both automation and logic control systems "
             + "are considered the most lucrative facilities. With the endeavor to provide familiarity on "
             + "automation and control to the students, the Instrumentation and Control Laboratory is equipped with "
             + "a Programmable Logic Controller (PLC) and a Computer Numerical Control (CNC) Lathe Machine."},
            {"Engineering Graphics Lab",
             "The Engineering Graphics Laboratory provides drafting tables and CAD workstations. Students learn "
             + "orthographic projection, isometric drawing and machine drawing by hand and in software. AutoCAD "
             + "and SolidWorks are used for 2D and 3D modeling. The lab develops the visualization skills essential "
             + "for design courses."},
            {"Engineering Materials Lab",
             "This laboratory studies the structure and properties of engineering materials. Students perform "
             + "tensile, hardness, impact and microstructural tests on metals and composites. Material selection "
             + "and heat treatment experiments reinforce theory. The lab supports courses in materials science and "
             + "manufacturing."},
            {"Ergonomics and Product Design Lab",
             "The Ergonomics and Product Design Laboratory focuses on human factors in engineering systems. "
             + "Students measure anthropometric data and evaluate workstation designs for comfort and safety. "
             + "Product design projects apply ergonomic principles from concept to prototype. The lab bridges "
             + "design theory with practical usability testing."},
            {"Fluid Mechanics Lab",
             "This laboratory demonstrates the principles of fluid statics and dynamics. Students use hydraulic "
             + "benches, pipe networks and flow meters to verify Bernoulli's equation and measure losses. Pump "
             + "characteristics and flow measurement techniques are studied experimentally. The lab supports fluid "
             + "mechanics and hydraulics courses."},
            {"Foundry and Casting Lab",
             "The Foundry and Casting Laboratory provides hands-on experience in metal casting processes. "
             + "Students prepare sand moulds, melt metal and cast simple components. Pattern making, moulding and "
             + "defect analysis are practiced step by step. The lab introduces students to one of the oldest yet "
             + "essential manufacturing processes."},
            {"Manufacturing Process Lab",
             "This laboratory covers conventional and non-conventional manufacturing processes. Students operate "
             + "lathe, milling, drilling, grinding and welding machines to produce parts. CNC programming and "
             + "additive manufacturing are also demonstrated. Process parameters and their effect on product "
             + "quality are emphasized."},
            {"Mechanical Engineering Lab",
             "The Mechanical Engineering Laboratory supports mechanics and machine design courses. Students test "
             + "material behavior under tension, compression, torsion and bending. Mechanisms, gears, bearings and "
             + "vibration experiments are conducted here. The lab strengthens understanding of machine elements and "
             + "their applications."},
            {"Solid Mechanics Lab",
             "This laboratory experimentally verifies the theories of solid mechanics. Students use universal "
             + "testing machines, strain gauges and extensometers to measure deformation and stress. Bending, "
             + "torsion and combined loading tests reinforce textbook concepts. The lab supports strength of "
             + "materials and structural analysis courses."},
            {"Thermodynamics and Heat Transfer Lab",
             "The Thermodynamics and Heat Transfer Laboratory demonstrates energy conversion and heat transfer "
             + "principles. Students operate steam generators, heat exchangers and refrigeration systems. "
             + "Conduction, convection and radiation experiments verify theoretical models. The lab supports "
             + "thermodynamics and energy systems courses."}
        });

        DEPARTMENTS.put("IPE", d);
    }

    // ====================================================================
    // FASHION DESIGN & APPAREL ENGINEERING
    // ====================================================================

    private static void buildFDAE() {
        DepartmentDetail d = new DepartmentDetail();
        d.setKey("FDAE");
        d.setName("Fashion Design & Apparel Engineering (FDAE)");
        d.setShortName("FDAE");
        d.setTagline("Explore the department overview, leadership, faculty, academic staff, research, laboratories and recent activities.");
        d.setOverview("Fashion Design and Apparel Engineering (FDAE) is a dynamic and multidisciplinary field that "
                + "combines creativity, engineering principles, textile science, and modern technology to meet the "
                + "ever-evolving demands of the global fashion and apparel industry. As Bangladesh continues to "
                + "strengthen its position as a leading hub for apparel manufacturing and fashion sourcing, the need "
                + "for skilled professionals with strong design capability, technical expertise, and innovative "
                + "thinking has become increasingly significant. The Department of Fashion Design and Apparel "
                + "Engineering is dedicated to developing competent graduates who possess a balanced understanding of "
                + "fashion design, apparel product development, textile materials, garment manufacturing processes, "
                + "and sustainable practices. The curriculum integrates creative design thinking with engineering "
                + "knowledge, ensuring alignment with both national priorities and international industry standards. "
                + "Through a blend of theoretical instruction, studio-based learning, laboratory practices, "
                + "industrial training, and research activities, students gain hands-on experience and practical "
                + "exposure to real-world fashion and apparel challenges.");
        d.setHeadMessage("Welcome to the Department of Fashion Design and Apparel Engineering (FDAE), one of the leading "
                + "departments at the Acadexa (Acadexa), offering "
                + "excellent educational and research facilities. We have advanced laboratory setups and truly "
                + "outstanding faculty members who ensure that our students gain a broad, real-world education. We "
                + "work hard to be the best, resulting in 100% job placement at home and abroad, and high employer "
                + "satisfaction. Our students are very active, participate in national and international "
                + "competitions, and win top positions. We continue to enhance our academic program and "
                + "state-of-the-art facilities. I conclude my message inviting you to visit our department's section "
                + "on the website.");
        d.setHead(WebsiteProfiles.get("akalam"));

        // Faculty members (6)
        d.getFaculty().add(member(d, "washim", "Md. Washim Akram", "Assistant Professor", "wakram@acadexa.edu", ""));
        d.getFaculty().add(member(d, "fdae-f2", "Darima Fairooz Shorna", "Lecturer", "dfshorna@acadexa.edu", ""));
        d.getFaculty().add(member(d, "fdae-f3", "Md. Redwanul Islam", "Lecturer", "redwanfd20@acadexa.edu", ""));
        d.getFaculty().add(member(d, "fdae-f4", "Md. Farhad Ahmed Bhuyan", "Lecturer", "fabhuyan@acadexa.edu", ""));
        d.getFaculty().add(member(d, "fdae-f5", "Naznin Akter", "Lecturer", "nakter@acadexa.edu", ""));
        d.getFaculty().add(member(d, "fdae-f6", "Priyanka Sarkar", "Lecturer", "psarkar@acadexa.edu", ""));

        // Academic staff (3)
        d.getStaff().add(member(d, "fdae-s1", "Anamika Majumder", "Senior Technical Officer", "amajumder@acadexa.edu", "+8801723269990"));
        d.getStaff().add(member(d, "fdae-s2", "Ananna Nourin", "Technical Officer", "anourin@acadexa.edu", "01760528698"));
        d.getStaff().add(member(d, "fdae-s3", "Rahul Islam Dukhu", "Hostel Boy", "rahulislamdukhu@acadexa.edu.com", "01767725162"));

        d.setPublications(new String[][]{
            {"Thermoplastic-polymer matrix composite of banana/betel nut husk fiber reinforcement",
             "Mollah, M. Z. I., Miah, M. S., Akram, M. W., Mahmud, S. H., Faruque, M. R. I., & Al-mugren", "2024"},
            {"Effect of Yarn Count, Weave Structure, Construction on Thermal Properties and Air Permeability of Fabrics",
             "Hoque, M. M. U., Ahmed, T., Zerin, I., & Islam, M. I.", "2022"}
        });

        d.setLabs(new String[][]{
            {"Design Studio Lab",
             "Design studio: this state-of-the-art facility supports the students to nurture and develop "
             + "creativity. Acadexa fashion design studio includes the latest APPLE desktop setups with Lectra "
             + "Moderis and Diamino software for fashion trend analysis and digital pattern creation. It has "
             + "international fashion magazines like ELLE, GQ, VOGUE, COSMOPOLITAN etc. To develop the design, "
             + "cutting, sewing and finishing operations, it has a pattern table, digital multifunctional sewing "
             + "machines and industrial pressing machines. To exhibit final garments it facilitates window "
             + "display mannequins. Art Gallery: Acadexa Fashion Art Gallery is established where several artworks "
             + "can be displayed at a time."},
            {"Drawing & Draping Lab",
             "The Drawing and Draping Laboratory develops essential fashion sketching and garment construction "
             + "skills. Students practice freehand drawing, croquis and technical flat sketching. Fabric draping "
             + "on dress forms builds an understanding of garment silhouette and fit. The lab also supports "
             + "pattern drafting and toile development for design projects."}
        });

        DEPARTMENTS.put("FDAE", d);
    }
}
