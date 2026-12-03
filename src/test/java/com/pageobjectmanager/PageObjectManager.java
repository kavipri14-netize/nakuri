package com.pageobjectmanager;

import com.pageobjectmodel.EduucationPage;
import com.pageobjectmodel.ProfileUpdatePage;
import com.pageobjectmodel.Resume_upload;
import com.utility.FileReaderManager;
import com. pageobjectmodel.LoginPage;

//import pageobjectmodel.CartPage;
//import pageobjectmodel.PlaceOrderPage;
//import pageobjectmodel.SearchPage;
//import pageobjectmodel.ProfileUpdatePage;
//import pageobjectmodel.ResumeHeadlinePage;
//import pageobjectmodel.Resume_upload;


public  class PageObjectManager {
    private FileReaderManager fileReaderManager;
    private static PageObjectManager pageObjectManager;
    private LoginPage loginPage;
    private ProfileUpdatePage profileupdatePage;
    private Resume_upload resume_upload = new Resume_upload();
    private EduucationPage eduucationPage;
    // private ResumeHeadlinePage resumeHeadlinepage;

    public FileReaderManager getFileReaderManager() {
        if (fileReaderManager == null) {
            fileReaderManager = new FileReaderManager();
        }
        return fileReaderManager;
    }

    public static PageObjectManager getPageObjectManager() {
        if (pageObjectManager == null) {
            pageObjectManager = new PageObjectManager();
        }
        return pageObjectManager;
    }

    public LoginPage getLoginPage() {
        if (loginPage == null) {
            loginPage = new LoginPage();
        }
        return loginPage;
    }

    public ProfileUpdatePage getProfileUpdatePage() {
        if (profileupdatePage == null) {
            profileupdatePage = new ProfileUpdatePage();
        }
        return profileupdatePage;
    }

    public Resume_upload getResume_upload() {
        if (resume_upload == null) {
            resume_upload = new Resume_upload();
        }
        return resume_upload;
    }
    public EduucationPage getEduucationPage(){
        if(eduucationPage==null){
            eduucationPage= new EduucationPage();
        }
        return eduucationPage;
    }
    }
    //public ResumeHeadlinePage getResumeHeadlinePage() {
    //   if(resumeHeadlinepage==null){
    //      resumeHeadlinepage= new ResumeHeadlinePage();
    // }
    // return resumeHeadlinepage;
    //  }




