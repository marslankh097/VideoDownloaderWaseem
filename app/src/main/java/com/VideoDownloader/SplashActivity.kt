package com.VideoDownloader

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.text.Html
import android.view.View
import android.widget.Toast
import com.VideoDownloader.videodownloaderwaseem.MainActivity
import com.VideoDownloader.videodownloaderwaseem.R
import kotlinx.android.synthetic.main.test.*

class SplashActivity :Activity(){

    var htmlprivacy: String = "<div class=\"TyBUR\">\n" +
            "        <p id=\"h.p_7QOF9O0n7Gds\" class=\"zfr3Q\"><strong><h1>Privacy Policy</h1></strong></p>\n" +
            "        <p id=\"h.p_iKQghlSU7Gzz\" class=\"zfr3Q\"><strong>MEDIA Studios</strong> built the <a class=\"dhtgD aw5Odc\" href=\"http://play.google.com/store/apps/details?id=com.mediastudio.allvideodownloader.downloadvideoshd.bestdownloader\" target=\"_blank\" rel=\"noopener\"><strong>All Video Downloader 2020</strong></a> app as an Ad Supported app. This SERVICE is provided by MEDIA Studios at no cost and is intended for use as is.</p>\n" +
            "        <p id=\"h.p_ydiisTYZ7Gz0\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_U6YBRXPy7Gz1\" class=\"zfr3Q\">This page is used to inform visitors regarding my policies with the collection, use, and disclosure of Personal Information if anyone decided to use my Service.</p>\n" +
            "        <p id=\"h.p_ovgw4Ko17Gz2\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_ARtp2aeM7Gz3\" class=\"zfr3Q\">If you choose to use my Service, then you agree to the collection and use of information in relation to this policy. The Personal Information that I collect is used for providing and improving the Service. I will not use or share your information with anyone except as described in this Privacy Policy.</p>\n" +
            "        <p id=\"h.p_oaMp6ZdG7Gz4\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_E5EsefQ87Gz5\" class=\"zfr3Q\">The terms used in this Privacy Policy have the same meanings as in our Terms and Conditions, which is accessible at Video Downloader 2020 unless otherwise defined in this Privacy Policy.</p>\n" +
            "        <p id=\"h.p_SCnWE8f37Gz6\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_YD8ESIiX7Gz8\" class=\"zfr3Q\"><strong>Information Collection and Use</strong></p>\n" +
            "        <p id=\"h.p_LsAmL7Ci7Gz9\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_jVTIsAEn7Gz_\" class=\"zfr3Q\">For a better experience, while using our Service, I may require you to provide us with certain personally identifiable information, including but not limited to Storage. The information that I request will be retained on your device and is not collected by me in any way.</p>\n" +
            "        <p id=\"h.p_8gR5Vb5Z7G0A\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_wTytOyWa7G0B\" class=\"zfr3Q\">The app does use third party services that may collect information used to identify you.</p>\n" +
            "        <p id=\"h.p_5SXF6S5i7G0C\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_5VNrvFJN7G0D\" class=\"zfr3Q\">Link to privacy policy of third party service providers used by the app</p>\n" +
            "        <p id=\"h.p_TbAJFXQ-7G0F\" class=\"zfr3Q\">&uuml; <a class=\"dhtgD aw5Odc\" href=\"https://policies.google.com/privacy\" target=\"_blank\" rel=\"noopener\">Google Play Services</a></p>\n" +
            "        <p id=\"h.p_ytrxSLTv7G0G\" class=\"zfr3Q\">&uuml; <a class=\"dhtgD aw5Odc\" href=\"https://support.google.com/admob/answer/6128543?hl=en\" target=\"_blank\" rel=\"noopener\">AdMob</a></p>\n" +
            "        <p id=\"h.p_jE5fEjy47G0H\" class=\"zfr3Q\">&uuml; <a class=\"dhtgD aw5Odc\" href=\"https://firebase.google.com/policies/analytics\" target=\"_blank\" rel=\"noopener\">Firebase Analytics</a></p>\n" +
            "        <p id=\"h.p_8kKHC00r7G0I\" class=\"zfr3Q\">&uuml; <a class=\"dhtgD aw5Odc\" href=\"https://www.google.com/url?q=https%3A%2F%2Fwww.facebook.com%2Fabout%2Fprivacy&amp;sa=D&amp;sntz=1&amp;usg=AFQjCNGntT_GlUsQyjZts0epOajktG3_8g\" target=\"_blank\" rel=\"noopener\">Facebook</a></p>\n" +
            "        <p id=\"h.p_GKynrULY7G0J\" class=\"zfr3Q\"><strong>Log Data</strong></p>\n" +
            "        <p id=\"h.p_N-t7vXC37G0K\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_DFJOu4tF7G0K\" class=\"zfr3Q\">I want to inform you that whenever you use my Service, in a case of an error in the app I collect data and information (through third party products) on your phone called Log Data. This Log Data may include information such as your device Internet Protocol (&ldquo;IP&rdquo;) address, device name, operating system version, the configuration of the app when utilizing my Service, the time and date of your use of the Service, and other statistics.</p>\n" +
            "        <p id=\"h.p_oQYGzVkv7G0L\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_W765fT_27G0M\" class=\"zfr3Q\"><strong>Cookies</strong></p>\n" +
            "        <p id=\"h.p_HBExo-N57G0N\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_bhZ3NsM_7G0O\" class=\"zfr3Q\">Cookies are files with a small amount of data that are commonly used as anonymous unique identifiers. These are sent to your browser from the websites that you visit and are stored on your device's internal memory.</p>\n" +
            "        <p id=\"h.p_LLne8_Wx7G0Q\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_-moO7lyQ7G0R\" class=\"zfr3Q\">This Service does not use these &ldquo;cookies&rdquo; explicitly. However, the app may use third party code and libraries that use &ldquo;cookies&rdquo; to collect information and improve their services. You have the option to either accept or refuse these cookies and know when a cookie is being sent to your device. If you choose to refuse our cookies, you may not be able to use some portions of this Service.</p>\n" +
            "        <p id=\"h.p_COarUjXl7G0S\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p__PVp6jji7G0T\" class=\"zfr3Q\"><strong>Service Providers</strong></p>\n" +
            "        <p id=\"h.p_XHZx6Mrd7G0U\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_peVgBJA-7G0V\" class=\"zfr3Q\">I may employ third-party companies and individuals due to the following reasons:</p>\n" +
            "        <p id=\"h.p_wMgCb4xx7G0W\" class=\"zfr3Q\">&middot; To facilitate our Service;</p>\n" +
            "        <p id=\"h.p_DunLVcdO7G0X\" class=\"zfr3Q\">&middot; To provide the Service on our behalf;</p>\n" +
            "        <p id=\"h.p_xfFRz9657G0Y\" class=\"zfr3Q\">&middot; To perform Service-related services; or</p>\n" +
            "        <p id=\"h.p_okLiSdM27G0Z\" class=\"zfr3Q\">&middot; To assist us in analyzing how our Service is used.</p>\n" +
            "        <p id=\"h.p_ZG91Xrwe7G0Z\" class=\"zfr3Q\">I want to inform users of this Service that these third parties have access to your Personal Information. The reason is to perform the tasks assigned to them on our behalf. However, they are obligated not to disclose or use the information for any other purpose.</p>\n" +
            "        <p id=\"h.p_pyWaSzL87G0a\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_RaIRLBHf7G0d\" class=\"zfr3Q\"><strong>Security</strong></p>\n" +
            "        <p id=\"h.p_HH28OeA07G0d\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_3TefZH_m7G0e\" class=\"zfr3Q\">I value your trust in providing us your Personal Information, thus we are striving to use commercially acceptable means of protecting it. But remember that no method of transmission over the internet, or method of electronic storage is 100% secure and reliable, and I cannot guarantee its absolute security.</p>\n" +
            "        <p id=\"h.p_4SN6yW997G0f\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_p8qqc4ZL7G0g\" class=\"zfr3Q\"><strong>Links to Other Sites</strong></p>\n" +
            "        <p id=\"h.p_aPHaE7LS7G0h\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_pwZ1n-he7G0i\" class=\"zfr3Q\">This Service may contain links to other sites. If you click on a third-party link, you will be directed to that site. Note that these external sites are not operated by me. Therefore, I strongly advise you to review the Privacy Policy of these websites. I have no control over and assume no responsibility for the content, privacy policies, or practices of any third-party sites or services.</p>\n" +
            "        <p id=\"h.p_1I0WePCN7G0j\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_EM6nctcl7G0k\" class=\"zfr3Q\"><strong>Children&rsquo;s Privacy</strong></p>\n" +
            "        <p id=\"h.p_wlW3A9Bu7G0l\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_rMYuPJ9e7G0n\" class=\"zfr3Q\">These Services do not address anyone under the age of 13. I do not knowingly collect personally identifiable information from children under 13. In the case I discover that a child under 13 has provided me with personal information, I immediately delete this from our servers. If you are a parent or guardian and you are aware that your child has provided us with personal information, please contact me so that I will be able to do necessary actions.</p>\n" +
            "        <p id=\"h.p_ezVGTSl-7G0o\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_piQXBK6D7G0p\" class=\"zfr3Q\"><strong>Changes to This Privacy Policy</strong></p>\n" +
            "        <p id=\"h.p_1D4KXHaj7G0r\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_peDbk_-C7G0s\" class=\"zfr3Q\">I may update our Privacy Policy from time to time. Thus, you are advised to review this page periodically for any changes. I will notify you of any changes by posting the new Privacy Policy on this page. These changes are effective immediately after they are posted on this page.</p>\n" +
            "        <p id=\"h.p_FbSGjcQK7G0s\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_NTDokbwK7G0t\" class=\"zfr3Q\"><strong>Disclaimer</strong></p>\n" +
            "        <p id=\"h.p_z594zVje7G0u\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_Q4_279I27G0v\" class=\"zfr3Q\">This app is not officially associated with any social site or app. Kindly take permission from the owners of downloaded videos before sharing and reposting it to other social media sites/apps. This app does Not Support YouTube Downloading due to their Terms of Service. This app does not allow any user to download private or encrypted videos from any website or social site. Our app is not responsible for any unauthorized actions, and or violation of IPR, copyrights or forgery; user is solely responsible for it.</p>\n" +
            "        <p id=\"h.p_XxdQ-9Ix7G0w\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_a-SBfhfx7G0x\" class=\"zfr3Q\"><strong>Permissions</strong></p>\n" +
            "        <p id=\"h.p_7Jf8lb0i7G0y\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_r7rmvGn37G0y\" class=\"zfr3Q\">We are taking permission of storage to store videos in your phone memory. This permission is necessary to save your selected video/s on cell phone for a better experience. Through this permission we can&rsquo;t access your any personal data, SD card memory and even already existing media files and pictures on your phone. Infect we can&rsquo;t access anything in your phone.</p>\n" +
            "        <p id=\"h.p_4yVNC9PD7G0z\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_UJya4ODC7G01\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_ZP4BPS007G03\" class=\"zfr3Q\"><strong>Contact Us</strong></p>\n" +
            "        <p id=\"h.p_5EDyBLY87G07\" class=\"zfr3Q\">&nbsp;</p>\n" +
            "        <p id=\"h.p_lNBa6MLS7G08\" class=\"zfr3Q\">If you have any questions or suggestions about my Privacy Policy, do not hesitate to contact me at <a class=\"dhtgD aw5Odc\" href=\"mailto:medistudioinc@gmail.com\" target=\"_blank\" rel=\"noopener\">medistudioinc@gmail.com</a></p>\n" +
            "    </div>"

    lateinit var prefs:AppPurchasesPrefs


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.test)

        privacy.setText(Html.fromHtml(htmlprivacy))

        prefs=AppPurchasesPrefs(this)



        if(prefs.getPrivacy())
        {
            mConsentCheckBox.isChecked=true
        }


        mConsentButton.setOnClickListener(View.OnClickListener {
            if (mConsentCheckBox.isChecked()) {


                prefs.setPrivacy(true)


                startActivity(
                    Intent(
                        this@SplashActivity,
                        LoadingActivity::class.java
                    )
                )
                finish()
            } else {
                Toast.makeText(
                    this@SplashActivity,
                    "Please check the Consent Check box First in order to use this application",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }
}