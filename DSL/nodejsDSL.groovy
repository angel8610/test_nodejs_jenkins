job('Aplicacion NodeJS DSL') {
    description('Aplicación Node JS DSL para el curso de Jenkins')
	customWorkspace('/var/jenkins_home/workspace/Java Maven App DSL')
    scm {
        git('https://github.com/angel8610/test_nodejs_jenkins.git', 'main') { node ->
            node / gitConfigName('angel8610')
            node / gitConfigEmail('donatoangel.bautista@gmail.com')
        }
    }
    triggers {
        scm('H/7 * * * *')
    }
    wrappers {
        nodejs('NodeJS')
    }
    steps {
        shell("npm install")
    }
    publishers {
		mailer('donatoangel.bautista@gmail.com', true, true)
		/**slackNotifier {
            notifyAborted(true)
            notifyEveryFailure(true)
            notifyNotBuilt(false)
            notifyUnstable(false)
            notifyBackToNormal(true)
            notifySuccess(true)
            notifyRepeatedFailure(false)
            startNotification(false)
            includeTestSummary(false)
            includeCustomMessage(false)
            customMessage(null)
            sendAs(null)
            commitInfoChoice('NONE')
            teamDomain(null)
            authToken(null)
        }*/
    }
}
