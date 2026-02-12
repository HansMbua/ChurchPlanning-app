package com.church.planning.app.dto;

//todo: to change church memeber name to id after authentication is added
public record ChurchServicePlanDto(
          long memberId,
          String lastName,
          String worshipSong,
          String praiseSong,
          String preachingTopic
) {}
