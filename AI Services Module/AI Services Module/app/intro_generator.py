def _split_skill_group(value: str):
    return [item.strip() for item in value.split(",") if item.strip()]


def _join_natural(items):
    values = [item for item in items if item]
    if not values:
        return ""
    if len(values) == 1:
        return values[0]
    if len(values) == 2:
        return f"{values[0]} and {values[1]}"
    return f"{', '.join(values[:-1])}, and {values[-1]}"


def _project_summary(project):
    text = project.title
    if project.tech:
        text += f" using {project.tech}"
    if project.duration:
        text += f" ({project.duration})"
    return text


def _experience_summary(exp):
    text = f"{exp.role} at {exp.company}"
    if exp.location:
        text += f", {exp.location}"
    if exp.duration:
        text += f" ({exp.duration})"
    return text


def _first_sentence(text: str):
    value = (text or "").strip()
    if not value:
        return ""
    for marker in [". ", "! ", "? "]:
        if marker in value:
            return value.split(marker, 1)[0].strip() + marker.strip()
    return value


def generate_intro(data):
    profile = data.personal_profile if hasattr(data, "personal_profile") else None

    skills = []
    skills.extend(_split_skill_group(data.skills.languages))
    skills.extend(_split_skill_group(data.skills.frameworks))
    skills.extend(_split_skill_group(data.skills.tools))
    skills.extend(_split_skill_group(data.skills.databases))
    profile_strengths = profile.strengths if profile and profile.strengths else []
    strengths = (skills + profile_strengths)[:4]

    education_text = ""
    if data.education and data.education.degree and data.education.college:
        education_text = f"{data.education.degree} at {data.education.college}"
    elif data.education:
        education_text = data.education.degree or data.education.college or ""

    about_parts = []
    if data.name:
        about_parts.append(f"I am {data.name}")
    if data.role:
        about_parts.append(f"currently working toward opportunities as a {data.role.lower()}")
    if education_text:
        about_parts.append(f"with academic background in {education_text}")
    if data.cgpa and data.cgpa > 0:
        about_parts.append(f"and a CGPA of {data.cgpa}")

    about_sentence = " ".join(about_parts).strip()
    if about_sentence and not about_sentence.endswith("."):
        about_sentence += "."

    strengths_sentence = (
        f"My key strengths are {_join_natural(strengths[:4])}."
        if strengths
        else "I have developed a good foundation in technical learning, teamwork, and practical problem solving."
    )

    about_paragraph = " ".join(
        part
        for part in [
            about_sentence,
            _first_sentence(data.summary),
            strengths_sentence,
        ]
        if part
    )

    if data.projects:
        top_projects = data.projects[:1]
        project_open = _join_natural([_project_summary(project) for project in top_projects])
        projects_paragraph = (
            f"One of my important projects is {project_open}, where I applied my technical knowledge to build a practical solution and improve my implementation skills."
        )
    else:
        projects_paragraph = (
            "I have worked on academic and practical assignments that helped me improve problem solving, planning, and implementation skills."
        )

    if data.experience:
        top_experiences = data.experience[:1]
        exp_open = _join_natural([_experience_summary(exp) for exp in top_experiences])
        experience_paragraph = f"My professional exposure includes {exp_open}, which helped me understand teamwork, responsibility, and real-world work expectations."
    else:
        experience_paragraph = (
            "As a fresher, I am focused on learning quickly, communicating clearly, and applying my knowledge through practical work."
        )

    certifications_text = _join_natural([cert.name for cert in data.certifications if cert.name])
    achievements_text = _join_natural([item for item in data.responsibilities if item])
    career_goal = profile.career_goal.strip() if profile and profile.career_goal else ""

    closing_chunks = []
    if certifications_text:
        closing_chunks.append(f"I have also completed certifications such as {certifications_text}.")
    if achievements_text:
        closing_chunks.append(f"Beyond academics, I have taken initiatives including {achievements_text}.")
    if career_goal:
        closing_chunks.append(f"My long-term goal is to {career_goal}.")
    closing_chunks.append(
        "I am looking for an opportunity where I can contribute sincerely, learn from experienced people, and grow as a professional."
    )
    closing_paragraph = " ".join(closing_chunks)

    self_introduction = (
        about_paragraph + "\n\n" + projects_paragraph + "\n\n" + experience_paragraph + "\n\n" + closing_paragraph
    )

    return {
        "headline": f"{data.education.degree} | {data.role if data.role else 'Aspiring Software Developer'}",
        "about_paragraph": about_paragraph,
        "projects_paragraph": projects_paragraph,
        "experience_paragraph": experience_paragraph,
        "closing_paragraph": closing_paragraph,
        "self_introduction": self_introduction,
    }
