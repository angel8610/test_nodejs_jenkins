job('Aplication NodeJS Docker DSL') {
    description('Aplicación Node JS Docker DSL para el curso de Jenkins')
	customWorkspace('/var/jenkins_home/workspace/Aplication NodeJS Docker DSL')
    scm {
        git('https://github.com/angel8610/test_nodejs_jenkins.git', 'main') { node ->
            node / gitConfigName('angel8610')
            node / gitConfigEmail('donatoangel.bautista@gmail.com')
        }
    }
    triggers {
        scm('H/7 * * * *')
		githubPush()
    }
    wrappers {
        nodejs('NodeJS')
    }
    steps {
        dockerBuildAndPublish {
            repositoryName('angel8610/nodejsapp')
            tag('${GIT_REVISION,length=7}')
            registryCredentials('angel86')
            forcePull(false)
            createFingerprints(false)
            skipDecorate()
        }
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
